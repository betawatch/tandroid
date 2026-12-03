// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class jr9 extends FrameLayout {
    public final ml9 a;
    public TL_iv.pageTableCell b;

    public jr9(Context context, rtb rtbVar) {
        super(context);
        ml9 ml9Var = new ml9(context, rtbVar);
        this.a = ml9Var;
        ml9Var.setTextSize(1, Math.max(8, lka.R0 - 2));
        ml9Var.setAllowNewlines(true);
        setCompact(false);
        addView(ml9Var, sye.e(-1, -2, 51));
    }

    public final void a() {
        ml9 ml9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ml9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        int i = pagetablecell.align_right ? 5 : pagetablecell.align_center ? 1 : 3;
        layoutParams.gravity = pagetablecell.valign_middle ? i | 16 : pagetablecell.valign_bottom ? i | 80 : i | 48;
        ml9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        ml9Var.setGravity(pagetablecell2.align_right ? 53 : pagetablecell2.align_center ? 49 : 51);
        ml9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((vr9.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TL_iv.pageTableCell pagetablecell) {
        boolean z;
        this.b = pagetablecell;
        a();
        CharSequence h = wob.h(pagetablecell);
        if (pagetablecell.header) {
            z = true;
            if (h.length() != 0) {
            }
            ml9 ml9Var = this.a;
            ml9Var.setAutoBold(z);
            ml9Var.setTextSilently(sx3.m(h, ml9Var.getPaint().getFontMetricsInt(), false, null, 0));
            ml9Var.f();
        }
        z = false;
        ml9 ml9Var2 = this.a;
        ml9Var2.setAutoBold(z);
        ml9Var2.setTextSilently(sx3.m(h, ml9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        ml9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ml9 ml9Var = this.a;
        if (ml9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) ml9Var.getLeft()) && x < ((float) ml9Var.getRight());
            boolean z2 = y < ((float) ml9Var.getTop()) || y >= ((float) ml9Var.getBottom());
            if (z && z2 && ml9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - ml9Var.getTop(), ml9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - ml9Var.getLeft(), max);
                boolean onTouchEvent = ml9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        ml9 ml9Var = this.a;
        if (z) {
            ml9Var.setPadding(ol.M(5.0f), ol.M(5.0f), ol.M(5.0f), ol.M(5.0f));
            ml9Var.setMinHeight(ol.M(18.0f));
        } else {
            ml9Var.setPadding(ol.M(12.0f), ol.M(8.0f), ol.M(12.0f), ol.M(9.0f));
            ml9Var.setMinHeight(ol.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}

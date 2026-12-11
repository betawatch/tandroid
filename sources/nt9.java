// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class nt9 extends FrameLayout {
    public final pn9 a;
    public TL_iv.pageTableCell b;

    public nt9(Context context, ewb ewbVar) {
        super(context);
        pn9 pn9Var = new pn9(context, ewbVar);
        this.a = pn9Var;
        pn9Var.setTextSize(1, Math.max(8, uma.R0 - 2));
        pn9Var.setAllowNewlines(true);
        setCompact(false);
        addView(pn9Var, b1f.e(-1, -2, 51));
    }

    public final void a() {
        pn9 pn9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pn9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        int i = pagetablecell.align_right ? 5 : pagetablecell.align_center ? 1 : 3;
        layoutParams.gravity = pagetablecell.valign_middle ? i | 16 : pagetablecell.valign_bottom ? i | 80 : i | 48;
        pn9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        pn9Var.setGravity(pagetablecell2.align_right ? 53 : pagetablecell2.align_center ? 49 : 51);
        pn9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((zt9.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TL_iv.pageTableCell pagetablecell) {
        boolean z;
        this.b = pagetablecell;
        a();
        CharSequence h = krb.h(pagetablecell);
        if (pagetablecell.header) {
            z = true;
            if (h.length() != 0) {
            }
            pn9 pn9Var = this.a;
            pn9Var.setAutoBold(z);
            pn9Var.setTextSilently(ay3.m(h, pn9Var.getPaint().getFontMetricsInt(), false, null, 0));
            pn9Var.f();
        }
        z = false;
        pn9 pn9Var2 = this.a;
        pn9Var2.setAutoBold(z);
        pn9Var2.setTextSilently(ay3.m(h, pn9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        pn9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        pn9 pn9Var = this.a;
        if (pn9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) pn9Var.getLeft()) && x < ((float) pn9Var.getRight());
            boolean z2 = y < ((float) pn9Var.getTop()) || y >= ((float) pn9Var.getBottom());
            if (z && z2 && pn9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - pn9Var.getTop(), pn9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - pn9Var.getLeft(), max);
                boolean onTouchEvent = pn9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        pn9 pn9Var = this.a;
        if (z) {
            pn9Var.setPadding(am.M(5.0f), am.M(5.0f), am.M(5.0f), am.M(5.0f));
            pn9Var.setMinHeight(am.M(18.0f));
        } else {
            pn9Var.setPadding(am.M(12.0f), am.M(8.0f), am.M(12.0f), am.M(9.0f));
            pn9Var.setMinHeight(am.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}

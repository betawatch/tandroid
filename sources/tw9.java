// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class tw9 extends FrameLayout {
    public final wq9 a;
    public TL_iv.pageTableCell b;

    public tw9(Context context, k0c k0cVar) {
        super(context);
        wq9 wq9Var = new wq9(context, k0cVar);
        this.a = wq9Var;
        wq9Var.setTextSize(1, Math.max(8, hqa.T0 - 2));
        wq9Var.setAllowNewlines(true);
        setCompact(false);
        addView(wq9Var, o6f.e(-1, -2, 51));
    }

    public final void a() {
        wq9 wq9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wq9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        int i = pagetablecell.align_right ? 5 : pagetablecell.align_center ? 1 : 3;
        layoutParams.gravity = pagetablecell.valign_middle ? i | 16 : pagetablecell.valign_bottom ? i | 80 : i | 48;
        wq9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        wq9Var.setGravity(pagetablecell2.align_right ? 53 : pagetablecell2.align_center ? 49 : 51);
        wq9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((fx9.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TL_iv.pageTableCell pagetablecell) {
        boolean z;
        this.b = pagetablecell;
        a();
        CharSequence h = pvb.h(pagetablecell);
        if (pagetablecell.header) {
            z = true;
            if (h.length() != 0) {
            }
            wq9 wq9Var = this.a;
            wq9Var.setAutoBold(z);
            wq9Var.setTextSilently(sy3.m(h, wq9Var.getPaint().getFontMetricsInt(), false, null, 0));
            wq9Var.f();
        }
        z = false;
        wq9 wq9Var2 = this.a;
        wq9Var2.setAutoBold(z);
        wq9Var2.setTextSilently(sy3.m(h, wq9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        wq9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        wq9 wq9Var = this.a;
        if (wq9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) wq9Var.getLeft()) && x < ((float) wq9Var.getRight());
            boolean z2 = y < ((float) wq9Var.getTop()) || y >= ((float) wq9Var.getBottom());
            if (z && z2 && wq9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - wq9Var.getTop(), wq9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - wq9Var.getLeft(), max);
                boolean onTouchEvent = wq9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        wq9 wq9Var = this.a;
        if (z) {
            wq9Var.setPadding(bm.M(5.0f), bm.M(5.0f), bm.M(5.0f), bm.M(5.0f));
            wq9Var.setMinHeight(bm.M(18.0f));
        } else {
            wq9Var.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(9.0f));
            wq9Var.setMinHeight(bm.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}

// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class tq9 extends FrameLayout {
    public final wk9 a;
    public TL_iv.pageTableCell b;

    public tq9(Context context, ysb ysbVar) {
        super(context);
        wk9 wk9Var = new wk9(context, ysbVar);
        this.a = wk9Var;
        wk9Var.setTextSize(1, Math.max(8, vja.S0 - 2));
        wk9Var.setAllowNewlines(true);
        setCompact(false);
        addView(wk9Var, uxe.e(-1, -2, 51));
    }

    public final void a() {
        wk9 wk9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wk9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        int i = pagetablecell.align_right ? 5 : pagetablecell.align_center ? 1 : 3;
        layoutParams.gravity = pagetablecell.valign_middle ? i | 16 : pagetablecell.valign_bottom ? i | 80 : i | 48;
        wk9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        wk9Var.setGravity(pagetablecell2.align_right ? 53 : pagetablecell2.align_center ? 49 : 51);
        wk9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((fr9.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TL_iv.pageTableCell pagetablecell) {
        boolean z;
        this.b = pagetablecell;
        a();
        CharSequence h = dob.h(pagetablecell);
        if (pagetablecell.header) {
            z = true;
            if (h.length() != 0) {
            }
            wk9 wk9Var = this.a;
            wk9Var.setAutoBold(z);
            wk9Var.setTextSilently(zw3.m(h, wk9Var.getPaint().getFontMetricsInt(), false, null, 0));
            wk9Var.f();
        }
        z = false;
        wk9 wk9Var2 = this.a;
        wk9Var2.setAutoBold(z);
        wk9Var2.setTextSilently(zw3.m(h, wk9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        wk9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        wk9 wk9Var = this.a;
        if (wk9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) wk9Var.getLeft()) && x < ((float) wk9Var.getRight());
            boolean z2 = y < ((float) wk9Var.getTop()) || y >= ((float) wk9Var.getBottom());
            if (z && z2 && wk9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - wk9Var.getTop(), wk9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - wk9Var.getLeft(), max);
                boolean onTouchEvent = wk9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        wk9 wk9Var = this.a;
        if (z) {
            wk9Var.setPadding(gl.M(5.0f), gl.M(5.0f), gl.M(5.0f), gl.M(5.0f));
            wk9Var.setMinHeight(gl.M(18.0f));
        } else {
            wk9Var.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(12.0f), gl.M(9.0f));
            wk9Var.setMinHeight(gl.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}

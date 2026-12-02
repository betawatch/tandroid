// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class uq9 extends FrameLayout {
    public final xk9 a;
    public TL_iv.pageTableCell b;

    public uq9(Context context, atb atbVar) {
        super(context);
        xk9 xk9Var = new xk9(context, atbVar);
        this.a = xk9Var;
        xk9Var.setTextSize(1, Math.max(8, wja.S0 - 2));
        xk9Var.setAllowNewlines(true);
        setCompact(false);
        addView(xk9Var, vxe.e(-1, -2, 51));
    }

    public final void a() {
        xk9 xk9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) xk9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        int i = pagetablecell.align_right ? 5 : pagetablecell.align_center ? 1 : 3;
        layoutParams.gravity = pagetablecell.valign_middle ? i | 16 : pagetablecell.valign_bottom ? i | 80 : i | 48;
        xk9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        xk9Var.setGravity(pagetablecell2.align_right ? 53 : pagetablecell2.align_center ? 49 : 51);
        xk9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((gr9.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TL_iv.pageTableCell pagetablecell) {
        boolean z;
        this.b = pagetablecell;
        a();
        CharSequence h = eob.h(pagetablecell);
        if (pagetablecell.header) {
            z = true;
            if (h.length() != 0) {
            }
            xk9 xk9Var = this.a;
            xk9Var.setAutoBold(z);
            xk9Var.setTextSilently(yw3.m(h, xk9Var.getPaint().getFontMetricsInt(), false, null, 0));
            xk9Var.f();
        }
        z = false;
        xk9 xk9Var2 = this.a;
        xk9Var2.setAutoBold(z);
        xk9Var2.setTextSilently(yw3.m(h, xk9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        xk9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        xk9 xk9Var = this.a;
        if (xk9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) xk9Var.getLeft()) && x < ((float) xk9Var.getRight());
            boolean z2 = y < ((float) xk9Var.getTop()) || y >= ((float) xk9Var.getBottom());
            if (z && z2 && xk9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - xk9Var.getTop(), xk9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - xk9Var.getLeft(), max);
                boolean onTouchEvent = xk9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        xk9 xk9Var = this.a;
        if (z) {
            xk9Var.setPadding(gl.M(5.0f), gl.M(5.0f), gl.M(5.0f), gl.M(5.0f));
            xk9Var.setMinHeight(gl.M(18.0f));
        } else {
            xk9Var.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(12.0f), gl.M(9.0f));
            xk9Var.setMinHeight(gl.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}

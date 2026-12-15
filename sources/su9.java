// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class su9 extends FrameLayout {
    public final vo9 a;
    public TL_iv.pageTableCell b;

    public su9(Context context, rxb rxbVar) {
        super(context);
        vo9 vo9Var = new vo9(context, rxbVar);
        this.a = vo9Var;
        vo9Var.setTextSize(1, Math.max(8, doa.S0 - 2));
        vo9Var.setAllowNewlines(true);
        setCompact(false);
        addView(vo9Var, x2f.e(-1, -2, 51));
    }

    public final void a() {
        vo9 vo9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vo9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        int i = pagetablecell.align_right ? 5 : pagetablecell.align_center ? 1 : 3;
        layoutParams.gravity = pagetablecell.valign_middle ? i | 16 : pagetablecell.valign_bottom ? i | 80 : i | 48;
        vo9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        vo9Var.setGravity(pagetablecell2.align_right ? 53 : pagetablecell2.align_center ? 49 : 51);
        vo9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((ev9.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TL_iv.pageTableCell pagetablecell) {
        boolean z;
        this.b = pagetablecell;
        a();
        CharSequence h = wsb.h(pagetablecell);
        if (pagetablecell.header) {
            z = true;
            if (h.length() != 0) {
            }
            vo9 vo9Var = this.a;
            vo9Var.setAutoBold(z);
            vo9Var.setTextSilently(oy3.m(h, vo9Var.getPaint().getFontMetricsInt(), false, null, 0));
            vo9Var.f();
        }
        z = false;
        vo9 vo9Var2 = this.a;
        vo9Var2.setAutoBold(z);
        vo9Var2.setTextSilently(oy3.m(h, vo9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        vo9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        vo9 vo9Var = this.a;
        if (vo9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) vo9Var.getLeft()) && x < ((float) vo9Var.getRight());
            boolean z2 = y < ((float) vo9Var.getTop()) || y >= ((float) vo9Var.getBottom());
            if (z && z2 && vo9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - vo9Var.getTop(), vo9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - vo9Var.getLeft(), max);
                boolean onTouchEvent = vo9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        vo9 vo9Var = this.a;
        if (z) {
            vo9Var.setPadding(bm.M(5.0f), bm.M(5.0f), bm.M(5.0f), bm.M(5.0f));
            vo9Var.setMinHeight(bm.M(18.0f));
        } else {
            vo9Var.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(9.0f));
            vo9Var.setMinHeight(bm.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}

// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class io9 extends FrameLayout {
    public final mi9 a;
    public TL_iv.pageTableCell b;

    public io9(Context context, kqb kqbVar) {
        super(context);
        mi9 mi9Var = new mi9(context, kqbVar);
        this.a = mi9Var;
        mi9Var.setTextSize(1, Math.max(8, kha.S0 - 2));
        mi9Var.setAllowNewlines(true);
        setCompact(false);
        addView(mi9Var, que.e(-1, -2, 51));
    }

    public final void a() {
        mi9 mi9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mi9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        int i = pagetablecell.align_right ? 5 : pagetablecell.align_center ? 1 : 3;
        layoutParams.gravity = pagetablecell.valign_middle ? i | 16 : pagetablecell.valign_bottom ? i | 80 : i | 48;
        mi9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        mi9Var.setGravity(pagetablecell2.align_right ? 53 : pagetablecell2.align_center ? 49 : 51);
        mi9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((uo9.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TL_iv.pageTableCell pagetablecell) {
        boolean z;
        this.b = pagetablecell;
        a();
        CharSequence h = plb.h(pagetablecell);
        if (pagetablecell.header) {
            z = true;
            if (h.length() != 0) {
            }
            mi9 mi9Var = this.a;
            mi9Var.setAutoBold(z);
            mi9Var.setTextSilently(yv3.m(h, mi9Var.getPaint().getFontMetricsInt(), false, null, 0));
            mi9Var.f();
        }
        z = false;
        mi9 mi9Var2 = this.a;
        mi9Var2.setAutoBold(z);
        mi9Var2.setTextSilently(yv3.m(h, mi9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        mi9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        mi9 mi9Var = this.a;
        if (mi9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) mi9Var.getLeft()) && x < ((float) mi9Var.getRight());
            boolean z2 = y < ((float) mi9Var.getTop()) || y >= ((float) mi9Var.getBottom());
            if (z && z2 && mi9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - mi9Var.getTop(), mi9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - mi9Var.getLeft(), max);
                boolean onTouchEvent = mi9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        mi9 mi9Var = this.a;
        if (z) {
            mi9Var.setPadding(gl.M(5.0f), gl.M(5.0f), gl.M(5.0f), gl.M(5.0f));
            mi9Var.setMinHeight(gl.M(18.0f));
        } else {
            mi9Var.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(12.0f), gl.M(9.0f));
            mi9Var.setMinHeight(gl.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}

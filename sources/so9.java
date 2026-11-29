// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class so9 extends FrameLayout {
    public final vi9 a;
    public TL_iv.pageTableCell b;

    public so9(Context context, wqb wqbVar) {
        super(context);
        vi9 vi9Var = new vi9(context, wqbVar);
        this.a = vi9Var;
        vi9Var.setTextSize(1, Math.max(8, rha.S0 - 2));
        vi9Var.setAllowNewlines(true);
        setCompact(false);
        addView(vi9Var, dve.e(-1, -2, 51));
    }

    public final void a() {
        vi9 vi9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vi9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        int i = pagetablecell.align_right ? 5 : pagetablecell.align_center ? 1 : 3;
        layoutParams.gravity = pagetablecell.valign_middle ? i | 16 : pagetablecell.valign_bottom ? i | 80 : i | 48;
        vi9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        vi9Var.setGravity(pagetablecell2.align_right ? 53 : pagetablecell2.align_center ? 49 : 51);
        vi9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((ep9.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TL_iv.pageTableCell pagetablecell) {
        boolean z;
        this.b = pagetablecell;
        a();
        CharSequence h = amb.h(pagetablecell);
        if (pagetablecell.header) {
            z = true;
            if (h.length() != 0) {
            }
            vi9 vi9Var = this.a;
            vi9Var.setAutoBold(z);
            vi9Var.setTextSilently(uw3.m(h, vi9Var.getPaint().getFontMetricsInt(), false, null, 0));
            vi9Var.f();
        }
        z = false;
        vi9 vi9Var2 = this.a;
        vi9Var2.setAutoBold(z);
        vi9Var2.setTextSilently(uw3.m(h, vi9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        vi9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        vi9 vi9Var = this.a;
        if (vi9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) vi9Var.getLeft()) && x < ((float) vi9Var.getRight());
            boolean z2 = y < ((float) vi9Var.getTop()) || y >= ((float) vi9Var.getBottom());
            if (z && z2 && vi9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - vi9Var.getTop(), vi9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - vi9Var.getLeft(), max);
                boolean onTouchEvent = vi9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        vi9 vi9Var = this.a;
        if (z) {
            vi9Var.setPadding(hm.L(5.0f), hm.L(5.0f), hm.L(5.0f), hm.L(5.0f));
            vi9Var.setMinHeight(hm.L(18.0f));
        } else {
            vi9Var.setPadding(hm.L(12.0f), hm.L(8.0f), hm.L(12.0f), hm.L(9.0f));
            vi9Var.setMinHeight(hm.L(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}

// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ut9 extends FrameLayout {
    public final yn9 a;
    public TL_iv.pageTableCell b;

    public ut9(Context context, iwb iwbVar) {
        super(context);
        yn9 yn9Var = new yn9(context, iwbVar);
        this.a = yn9Var;
        yn9Var.setTextSize(1, Math.max(8, bna.R0 - 2));
        yn9Var.setAllowNewlines(true);
        setCompact(false);
        addView(yn9Var, k1f.e(-1, -2, 51));
    }

    public final void a() {
        yn9 yn9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) yn9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        int i = pagetablecell.align_right ? 5 : pagetablecell.align_center ? 1 : 3;
        layoutParams.gravity = pagetablecell.valign_middle ? i | 16 : pagetablecell.valign_bottom ? i | 80 : i | 48;
        yn9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        yn9Var.setGravity(pagetablecell2.align_right ? 53 : pagetablecell2.align_center ? 49 : 51);
        yn9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((hu9.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TL_iv.pageTableCell pagetablecell) {
        boolean z;
        this.b = pagetablecell;
        a();
        CharSequence h = orb.h(pagetablecell);
        if (pagetablecell.header) {
            z = true;
            if (h.length() != 0) {
            }
            yn9 yn9Var = this.a;
            yn9Var.setAutoBold(z);
            yn9Var.setTextSilently(dy3.m(h, yn9Var.getPaint().getFontMetricsInt(), false, null, 0));
            yn9Var.f();
        }
        z = false;
        yn9 yn9Var2 = this.a;
        yn9Var2.setAutoBold(z);
        yn9Var2.setTextSilently(dy3.m(h, yn9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        yn9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        yn9 yn9Var = this.a;
        if (yn9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) yn9Var.getLeft()) && x < ((float) yn9Var.getRight());
            boolean z2 = y < ((float) yn9Var.getTop()) || y >= ((float) yn9Var.getBottom());
            if (z && z2 && yn9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - yn9Var.getTop(), yn9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - yn9Var.getLeft(), max);
                boolean onTouchEvent = yn9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        yn9 yn9Var = this.a;
        if (z) {
            yn9Var.setPadding(bm.M(5.0f), bm.M(5.0f), bm.M(5.0f), bm.M(5.0f));
            yn9Var.setMinHeight(bm.M(18.0f));
        } else {
            yn9Var.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(9.0f));
            yn9Var.setMinHeight(bm.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}

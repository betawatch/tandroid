// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class qp9 extends FrameLayout {
    public final tj9 a;
    public TL_iv.pageTableCell b;

    public qp9(Context context, trb trbVar) {
        super(context);
        tj9 tj9Var = new tj9(context, trbVar);
        this.a = tj9Var;
        tj9Var.setTextSize(1, Math.max(8, qia.S0 - 2));
        tj9Var.setAllowNewlines(true);
        setCompact(false);
        addView(tj9Var, rwe.e(-1, -2, 51));
    }

    public final void a() {
        tj9 tj9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tj9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        int i = pagetablecell.align_right ? 5 : pagetablecell.align_center ? 1 : 3;
        layoutParams.gravity = pagetablecell.valign_middle ? i | 16 : pagetablecell.valign_bottom ? i | 80 : i | 48;
        tj9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        tj9Var.setGravity(pagetablecell2.align_right ? 53 : pagetablecell2.align_center ? 49 : 51);
        tj9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((cq9.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TL_iv.pageTableCell pagetablecell) {
        boolean z;
        this.b = pagetablecell;
        a();
        CharSequence h = xmb.h(pagetablecell);
        if (pagetablecell.header) {
            z = true;
            if (h.length() != 0) {
            }
            tj9 tj9Var = this.a;
            tj9Var.setAutoBold(z);
            tj9Var.setTextSilently(bw3.m(h, tj9Var.getPaint().getFontMetricsInt(), false, null, 0));
            tj9Var.f();
        }
        z = false;
        tj9 tj9Var2 = this.a;
        tj9Var2.setAutoBold(z);
        tj9Var2.setTextSilently(bw3.m(h, tj9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        tj9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        tj9 tj9Var = this.a;
        if (tj9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) tj9Var.getLeft()) && x < ((float) tj9Var.getRight());
            boolean z2 = y < ((float) tj9Var.getTop()) || y >= ((float) tj9Var.getBottom());
            if (z && z2 && tj9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - tj9Var.getTop(), tj9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - tj9Var.getLeft(), max);
                boolean onTouchEvent = tj9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        tj9 tj9Var = this.a;
        if (z) {
            tj9Var.setPadding(hl.M(5.0f), hl.M(5.0f), hl.M(5.0f), hl.M(5.0f));
            tj9Var.setMinHeight(hl.M(18.0f));
        } else {
            tj9Var.setPadding(hl.M(12.0f), hl.M(8.0f), hl.M(12.0f), hl.M(9.0f));
            tj9Var.setMinHeight(hl.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}

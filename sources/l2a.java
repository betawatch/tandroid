// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class l2a extends FrameLayout {
    public final pw9 a;
    public TL_iv.pageTableCell b;

    public l2a(Context context, z6c z6cVar) {
        super(context);
        pw9 pw9Var = new pw9(context, z6cVar);
        this.a = pw9Var;
        pw9Var.setTextSize(1, Math.max(8, xwa.S0 - 2));
        pw9Var.setAllowNewlines(true);
        setCompact(false);
        addView(pw9Var, eff.e(-1, -2, 51));
    }

    public final void a() {
        pw9 pw9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pw9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        int i = pagetablecell.align_right ? 5 : pagetablecell.align_center ? 1 : 3;
        layoutParams.gravity = pagetablecell.valign_middle ? i | 16 : pagetablecell.valign_bottom ? i | 80 : i | 48;
        pw9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        pw9Var.setGravity(pagetablecell2.align_right ? 53 : pagetablecell2.align_center ? 49 : 51);
        pw9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((x2a.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TL_iv.pageTableCell pagetablecell) {
        boolean z;
        this.b = pagetablecell;
        a();
        CharSequence h = f2c.h(pagetablecell);
        if (pagetablecell.header) {
            z = true;
            if (h.length() != 0) {
            }
            pw9 pw9Var = this.a;
            pw9Var.setAutoBold(z);
            pw9Var.setTextSilently(s24.m(h, pw9Var.getPaint().getFontMetricsInt(), false, null, 0));
            pw9Var.f();
        }
        z = false;
        pw9 pw9Var2 = this.a;
        pw9Var2.setAutoBold(z);
        pw9Var2.setTextSilently(s24.m(h, pw9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        pw9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        pw9 pw9Var = this.a;
        if (pw9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) pw9Var.getLeft()) && x < ((float) pw9Var.getRight());
            boolean z2 = y < ((float) pw9Var.getTop()) || y >= ((float) pw9Var.getBottom());
            if (z && z2 && pw9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - pw9Var.getTop(), pw9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - pw9Var.getLeft(), max);
                boolean onTouchEvent = pw9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        pw9 pw9Var = this.a;
        if (z) {
            pw9Var.setPadding(cn.M(5.0f), cn.M(5.0f), cn.M(5.0f), cn.M(5.0f));
            pw9Var.setMinHeight(cn.M(18.0f));
        } else {
            pw9Var.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(9.0f));
            pw9Var.setMinHeight(cn.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}

// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class f3a extends FrameLayout {
    public final ix9 a;
    public TL_iv.pageTableCell b;

    public f3a(Context context, krd krdVar) {
        super(context);
        ix9 ix9Var = new ix9(context, krdVar);
        this.a = ix9Var;
        ix9Var.setTextSize(1, Math.max(8, pxa.S0 - 2));
        ix9Var.setAllowNewlines(true);
        setCompact(false);
        addView(ix9Var, tzg.e(-1, -2, 51));
    }

    public final void a() {
        ix9 ix9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ix9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        int i = pagetablecell.align_right ? 5 : pagetablecell.align_center ? 1 : 3;
        layoutParams.gravity = pagetablecell.valign_middle ? i | 16 : pagetablecell.valign_bottom ? i | 80 : i | 48;
        ix9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        ix9Var.setGravity(pagetablecell2.align_right ? 53 : pagetablecell2.align_center ? 49 : 51);
        ix9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((r3a.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TL_iv.pageTableCell pagetablecell) {
        boolean z;
        this.b = pagetablecell;
        a();
        CharSequence h = qmd.h(pagetablecell);
        if (pagetablecell.header) {
            z = true;
            if (h.length() != 0) {
            }
            ix9 ix9Var = this.a;
            ix9Var.setAutoBold(z);
            ix9Var.setTextSilently(p24.m(h, ix9Var.getPaint().getFontMetricsInt(), false, null, 0));
            ix9Var.f();
        }
        z = false;
        ix9 ix9Var2 = this.a;
        ix9Var2.setAutoBold(z);
        ix9Var2.setTextSilently(p24.m(h, ix9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        ix9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ix9 ix9Var = this.a;
        if (ix9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) ix9Var.getLeft()) && x < ((float) ix9Var.getRight());
            boolean z2 = y < ((float) ix9Var.getTop()) || y >= ((float) ix9Var.getBottom());
            if (z && z2 && ix9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - ix9Var.getTop(), ix9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - ix9Var.getLeft(), max);
                boolean onTouchEvent = ix9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        ix9 ix9Var = this.a;
        if (z) {
            ix9Var.setPadding(an.M(5.0f), an.M(5.0f), an.M(5.0f), an.M(5.0f));
            ix9Var.setMinHeight(an.M(18.0f));
        } else {
            ix9Var.setPadding(an.M(12.0f), an.M(8.0f), an.M(12.0f), an.M(9.0f));
            ix9Var.setMinHeight(an.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}

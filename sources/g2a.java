// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class g2a extends FrameLayout {
    public final jw9 a;
    public TL_iv.pageTableCell b;

    public g2a(Context context, bqd bqdVar) {
        super(context);
        jw9 jw9Var = new jw9(context, bqdVar);
        this.a = jw9Var;
        jw9Var.setTextSize(1, Math.max(8, pwa.S0 - 2));
        jw9Var.setAllowNewlines(true);
        setCompact(false);
        addView(jw9Var, hyg.e(-1, -2, 51));
    }

    public final void a() {
        jw9 jw9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jw9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        int i = pagetablecell.align_right ? 5 : pagetablecell.align_center ? 1 : 3;
        layoutParams.gravity = pagetablecell.valign_middle ? i | 16 : pagetablecell.valign_bottom ? i | 80 : i | 48;
        jw9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        jw9Var.setGravity(pagetablecell2.align_right ? 53 : pagetablecell2.align_center ? 49 : 51);
        jw9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((s2a.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TL_iv.pageTableCell pagetablecell) {
        boolean z;
        this.b = pagetablecell;
        a();
        CharSequence h = hld.h(pagetablecell);
        if (pagetablecell.header) {
            z = true;
            if (h.length() != 0) {
            }
            jw9 jw9Var = this.a;
            jw9Var.setAutoBold(z);
            jw9Var.setTextSilently(o24.m(h, jw9Var.getPaint().getFontMetricsInt(), false, null, 0));
            jw9Var.f();
        }
        z = false;
        jw9 jw9Var2 = this.a;
        jw9Var2.setAutoBold(z);
        jw9Var2.setTextSilently(o24.m(h, jw9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        jw9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        jw9 jw9Var = this.a;
        if (jw9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) jw9Var.getLeft()) && x < ((float) jw9Var.getRight());
            boolean z2 = y < ((float) jw9Var.getTop()) || y >= ((float) jw9Var.getBottom());
            if (z && z2 && jw9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - jw9Var.getTop(), jw9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - jw9Var.getLeft(), max);
                boolean onTouchEvent = jw9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        jw9 jw9Var = this.a;
        if (z) {
            jw9Var.setPadding(an.M(5.0f), an.M(5.0f), an.M(5.0f), an.M(5.0f));
            jw9Var.setMinHeight(an.M(18.0f));
        } else {
            jw9Var.setPadding(an.M(12.0f), an.M(8.0f), an.M(12.0f), an.M(9.0f));
            jw9Var.setMinHeight(an.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}

// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class kr9 extends FrameLayout {
    public final nl9 a;
    public TL_iv.pageTableCell b;

    public kr9(Context context, stb stbVar) {
        super(context);
        nl9 nl9Var = new nl9(context, stbVar);
        this.a = nl9Var;
        nl9Var.setTextSize(1, Math.max(8, mka.R0 - 2));
        nl9Var.setAllowNewlines(true);
        setCompact(false);
        addView(nl9Var, sye.e(-1, -2, 51));
    }

    public final void a() {
        nl9 nl9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nl9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        int i = pagetablecell.align_right ? 5 : pagetablecell.align_center ? 1 : 3;
        layoutParams.gravity = pagetablecell.valign_middle ? i | 16 : pagetablecell.valign_bottom ? i | 80 : i | 48;
        nl9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        nl9Var.setGravity(pagetablecell2.align_right ? 53 : pagetablecell2.align_center ? 49 : 51);
        nl9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((wr9.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TL_iv.pageTableCell pagetablecell) {
        boolean z;
        this.b = pagetablecell;
        a();
        CharSequence h = xob.h(pagetablecell);
        if (pagetablecell.header) {
            z = true;
            if (h.length() != 0) {
            }
            nl9 nl9Var = this.a;
            nl9Var.setAutoBold(z);
            nl9Var.setTextSilently(tx3.m(h, nl9Var.getPaint().getFontMetricsInt(), false, null, 0));
            nl9Var.f();
        }
        z = false;
        nl9 nl9Var2 = this.a;
        nl9Var2.setAutoBold(z);
        nl9Var2.setTextSilently(tx3.m(h, nl9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        nl9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        nl9 nl9Var = this.a;
        if (nl9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) nl9Var.getLeft()) && x < ((float) nl9Var.getRight());
            boolean z2 = y < ((float) nl9Var.getTop()) || y >= ((float) nl9Var.getBottom());
            if (z && z2 && nl9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - nl9Var.getTop(), nl9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - nl9Var.getLeft(), max);
                boolean onTouchEvent = nl9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        nl9 nl9Var = this.a;
        if (z) {
            nl9Var.setPadding(pl.M(5.0f), pl.M(5.0f), pl.M(5.0f), pl.M(5.0f));
            nl9Var.setMinHeight(pl.M(18.0f));
        } else {
            nl9Var.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(12.0f), pl.M(9.0f));
            nl9Var.setMinHeight(pl.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}

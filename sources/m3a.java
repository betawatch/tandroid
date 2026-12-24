// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class m3a extends FrameLayout {
    public final px9 a;
    public TL_iv.pageTableCell b;

    public m3a(Context context, h8c h8cVar) {
        super(context);
        px9 px9Var = new px9(context, h8cVar);
        this.a = px9Var;
        px9Var.setTextSize(1, Math.max(8, yxa.S0 - 2));
        px9Var.setAllowNewlines(true);
        setCompact(false);
        addView(px9Var, mgf.e(-1, -2, 51));
    }

    public final void a() {
        px9 px9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) px9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        int i = pagetablecell.align_right ? 5 : pagetablecell.align_center ? 1 : 3;
        layoutParams.gravity = pagetablecell.valign_middle ? i | 16 : pagetablecell.valign_bottom ? i | 80 : i | 48;
        px9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        px9Var.setGravity(pagetablecell2.align_right ? 53 : pagetablecell2.align_center ? 49 : 51);
        px9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((y3a.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TL_iv.pageTableCell pagetablecell) {
        boolean z;
        this.b = pagetablecell;
        a();
        CharSequence h = l3c.h(pagetablecell);
        if (pagetablecell.header) {
            z = true;
            if (h.length() != 0) {
            }
            px9 px9Var = this.a;
            px9Var.setAutoBold(z);
            px9Var.setTextSilently(u24.m(h, px9Var.getPaint().getFontMetricsInt(), false, null, 0));
            px9Var.f();
        }
        z = false;
        px9 px9Var2 = this.a;
        px9Var2.setAutoBold(z);
        px9Var2.setTextSilently(u24.m(h, px9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        px9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        px9 px9Var = this.a;
        if (px9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) px9Var.getLeft()) && x < ((float) px9Var.getRight());
            boolean z2 = y < ((float) px9Var.getTop()) || y >= ((float) px9Var.getBottom());
            if (z && z2 && px9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - px9Var.getTop(), px9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - px9Var.getLeft(), max);
                boolean onTouchEvent = px9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        px9 px9Var = this.a;
        if (z) {
            px9Var.setPadding(cn.M(5.0f), cn.M(5.0f), cn.M(5.0f), cn.M(5.0f));
            px9Var.setMinHeight(cn.M(18.0f));
        } else {
            px9Var.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(9.0f));
            px9Var.setMinHeight(cn.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}

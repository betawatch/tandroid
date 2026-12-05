// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class os9 extends FrameLayout {
    public final tm9 a;
    public TL_iv.pageTableCell b;

    public os9(Context context, hvb hvbVar) {
        super(context);
        tm9 tm9Var = new tm9(context, hvbVar);
        this.a = tm9Var;
        tm9Var.setTextSize(1, Math.max(8, tla.R0 - 2));
        tm9Var.setAllowNewlines(true);
        setCompact(false);
        addView(tm9Var, j0f.e(-1, -2, 51));
    }

    public final void a() {
        tm9 tm9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tm9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        int i = pagetablecell.align_right ? 5 : pagetablecell.align_center ? 1 : 3;
        layoutParams.gravity = pagetablecell.valign_middle ? i | 16 : pagetablecell.valign_bottom ? i | 80 : i | 48;
        tm9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        tm9Var.setGravity(pagetablecell2.align_right ? 53 : pagetablecell2.align_center ? 49 : 51);
        tm9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((bt9.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TL_iv.pageTableCell pagetablecell) {
        boolean z;
        this.b = pagetablecell;
        a();
        CharSequence h = kqb.h(pagetablecell);
        if (pagetablecell.header) {
            z = true;
            if (h.length() != 0) {
            }
            tm9 tm9Var = this.a;
            tm9Var.setAutoBold(z);
            tm9Var.setTextSilently(ux3.m(h, tm9Var.getPaint().getFontMetricsInt(), false, null, 0));
            tm9Var.f();
        }
        z = false;
        tm9 tm9Var2 = this.a;
        tm9Var2.setAutoBold(z);
        tm9Var2.setTextSilently(ux3.m(h, tm9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        tm9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        tm9 tm9Var = this.a;
        if (tm9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) tm9Var.getLeft()) && x < ((float) tm9Var.getRight());
            boolean z2 = y < ((float) tm9Var.getTop()) || y >= ((float) tm9Var.getBottom());
            if (z && z2 && tm9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - tm9Var.getTop(), tm9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - tm9Var.getLeft(), max);
                boolean onTouchEvent = tm9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        tm9 tm9Var = this.a;
        if (z) {
            tm9Var.setPadding(pl.M(5.0f), pl.M(5.0f), pl.M(5.0f), pl.M(5.0f));
            tm9Var.setMinHeight(pl.M(18.0f));
        } else {
            tm9Var.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(12.0f), pl.M(9.0f));
            tm9Var.setMinHeight(pl.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}

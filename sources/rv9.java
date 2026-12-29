// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class rv9 extends FrameLayout {
    public final wp9 a;
    public ikc b;

    public rv9(Context context, ule uleVar) {
        super(context);
        wp9 wp9Var = new wp9(context, uleVar);
        this.a = wp9Var;
        wp9Var.setTextSize(1, Math.max(8, apa.S0 - 2));
        wp9Var.setAllowNewlines(true);
        setCompact(false);
        addView(wp9Var, euh.e(-1, -2, 51));
    }

    public final void a() {
        wp9 wp9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wp9Var.getLayoutParams();
        ikc ikcVar = this.b;
        int i = ikcVar.align_right ? 5 : ikcVar.align_center ? 1 : 3;
        layoutParams.gravity = ikcVar.valign_middle ? i | 16 : ikcVar.valign_bottom ? i | 80 : i | 48;
        wp9Var.setLayoutParams(layoutParams);
        ikc ikcVar2 = this.b;
        wp9Var.setGravity(ikcVar2.align_right ? 53 : ikcVar2.align_center ? 49 : 51);
        wp9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((dw9.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ikc ikcVar) {
        boolean z;
        this.b = ikcVar;
        a();
        CharSequence h = dhe.h(ikcVar);
        if (ikcVar.header) {
            z = true;
            if (h.length() != 0) {
            }
            wp9 wp9Var = this.a;
            wp9Var.setAutoBold(z);
            wp9Var.setTextSilently(oz3.m(h, wp9Var.getPaint().getFontMetricsInt(), false, null, 0));
            wp9Var.f();
        }
        z = false;
        wp9 wp9Var2 = this.a;
        wp9Var2.setAutoBold(z);
        wp9Var2.setTextSilently(oz3.m(h, wp9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        wp9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        wp9 wp9Var = this.a;
        if (wp9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) wp9Var.getLeft()) && x < ((float) wp9Var.getRight());
            boolean z2 = y < ((float) wp9Var.getTop()) || y >= ((float) wp9Var.getBottom());
            if (z && z2 && wp9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - wp9Var.getTop(), wp9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - wp9Var.getLeft(), max);
                boolean onTouchEvent = wp9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        wp9 wp9Var = this.a;
        if (z) {
            wp9Var.setPadding(nm.M(5.0f), nm.M(5.0f), nm.M(5.0f), nm.M(5.0f));
            wp9Var.setMinHeight(nm.M(18.0f));
        } else {
            wp9Var.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(9.0f));
            wp9Var.setMinHeight(nm.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}

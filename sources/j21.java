// default package

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class j21 extends FrameLayout {
    public final /* synthetic */ t31 E;
    public final x21 a;
    public final Rect b;
    public final GestureDetector c;
    public boolean d;
    public boolean e;
    public float f;
    public float h;
    public float n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public final /* synthetic */ FrameLayout y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j21(t31 t31Var, x21 x21Var, FrameLayout frameLayout) {
        super(x21Var.getContext());
        this.E = t31Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = x21Var;
        GestureDetector gestureDetector = new GestureDetector(x21Var.getContext(), new i31(this, x21Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(x21Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0119  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        boolean z = this.e;
        x21 x21Var = this.a;
        if (!z) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            Rect rect = this.b;
            x21Var.getHitRect(rect);
            if (!rect.contains((int) x, (int) y)) {
                return false;
            }
        }
        this.c.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        FrameLayout frameLayout = this.y;
        t31 t31Var = this.E;
        byte b = 1;
        if (actionMasked == 0) {
            if (!this.e && !this.s) {
                x21Var.animate().cancel();
                this.n = 0.0f;
                this.h = 0.0f;
                this.r = false;
                this.f = x21Var.getTranslationX();
                System.currentTimeMillis();
                t31 t31Var2 = x21Var.bulletin;
                this.d = t31Var2 == null || t31Var2.n;
                this.e = true;
                t31Var.i(false);
                if (frameLayout.getParent() != null) {
                    frameLayout.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (x21Var.onClickListener != null) {
                    x21Var.setPressed(true);
                    return true;
                }
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && this.e) {
            if (!this.s) {
                if (Math.abs(this.f) > x21Var.getWidth() / 3.0f) {
                    float signum = Math.signum(this.f) * x21Var.getWidth();
                    float f = this.f;
                    x21Var.animate().translationX(signum).alpha(((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) < 0 && this.w) || ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0 && this.x) ? 0.0f : 1.0f).setDuration(200L).setInterpolator(ol.G).withEndAction(new ut(this, signum, b)).start();
                    this.e = false;
                    t31Var.i(true);
                    if (frameLayout.getParent() != null) {
                        frameLayout.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    if (x21Var.onClickListener != null) {
                        x21Var.setPressed(false);
                    }
                } else {
                    x21Var.animate().translationX(0.0f).alpha(1.0f).setDuration(200L).start();
                }
            }
            if (actionMasked == 1 && x21Var.isPressed() && (onClickListener = x21Var.onClickListener) != null && !this.r) {
                onClickListener.onClick(x21Var);
            }
            this.e = false;
            t31Var.i(true);
            if (frameLayout.getParent() != null) {
            }
            if (x21Var.onClickListener != null) {
            }
        }
        return true;
    }
}

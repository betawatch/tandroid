// default package

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class f31 extends FrameLayout {
    public final /* synthetic */ o41 H;
    public final t31 a;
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
    public f31(o41 o41Var, t31 t31Var, FrameLayout frameLayout) {
        super(t31Var.getContext());
        this.H = o41Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = t31Var;
        GestureDetector gestureDetector = new GestureDetector(t31Var.getContext(), new d41(this, t31Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(t31Var);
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
        t31 t31Var = this.a;
        if (!z) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            Rect rect = this.b;
            t31Var.getHitRect(rect);
            if (!rect.contains((int) x, (int) y)) {
                return false;
            }
        }
        this.c.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        FrameLayout frameLayout = this.y;
        o41 o41Var = this.H;
        byte b = 1;
        if (actionMasked == 0) {
            if (!this.e && !this.s) {
                t31Var.animate().cancel();
                this.n = 0.0f;
                this.h = 0.0f;
                this.r = false;
                this.f = t31Var.getTranslationX();
                System.currentTimeMillis();
                o41 o41Var2 = t31Var.bulletin;
                this.d = o41Var2 == null || o41Var2.n;
                this.e = true;
                o41Var.i(false);
                if (frameLayout.getParent() != null) {
                    frameLayout.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (t31Var.onClickListener != null) {
                    t31Var.setPressed(true);
                    return true;
                }
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && this.e) {
            if (!this.s) {
                if (Math.abs(this.f) > t31Var.getWidth() / 3.0f) {
                    float signum = Math.signum(this.f) * t31Var.getWidth();
                    float f = this.f;
                    t31Var.animate().translationX(signum).alpha(((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) < 0 && this.w) || ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0 && this.x) ? 0.0f : 1.0f).setDuration(200L).setInterpolator(nm.G).withEndAction(new su(this, signum, b)).start();
                    this.e = false;
                    o41Var.i(true);
                    if (frameLayout.getParent() != null) {
                        frameLayout.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    if (t31Var.onClickListener != null) {
                        t31Var.setPressed(false);
                    }
                } else {
                    t31Var.animate().translationX(0.0f).alpha(1.0f).setDuration(200L).start();
                }
            }
            if (actionMasked == 1 && t31Var.isPressed() && (onClickListener = t31Var.onClickListener) != null && !this.r) {
                onClickListener.onClick(t31Var);
            }
            this.e = false;
            o41Var.i(true);
            if (frameLayout.getParent() != null) {
            }
            if (t31Var.onClickListener != null) {
            }
        }
        return true;
    }
}

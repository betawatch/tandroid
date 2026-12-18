// default package

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class m31 extends FrameLayout {
    public final /* synthetic */ w41 H;
    public final a41 a;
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
    public m31(w41 w41Var, a41 a41Var, FrameLayout frameLayout) {
        super(a41Var.getContext());
        this.H = w41Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = a41Var;
        GestureDetector gestureDetector = new GestureDetector(a41Var.getContext(), new l41(this, a41Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(a41Var);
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
        a41 a41Var = this.a;
        if (!z) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            Rect rect = this.b;
            a41Var.getHitRect(rect);
            if (!rect.contains((int) x, (int) y)) {
                return false;
            }
        }
        this.c.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        FrameLayout frameLayout = this.y;
        w41 w41Var = this.H;
        byte b = 1;
        if (actionMasked == 0) {
            if (!this.e && !this.s) {
                a41Var.animate().cancel();
                this.n = 0.0f;
                this.h = 0.0f;
                this.r = false;
                this.f = a41Var.getTranslationX();
                System.currentTimeMillis();
                w41 w41Var2 = a41Var.bulletin;
                this.d = w41Var2 == null || w41Var2.n;
                this.e = true;
                w41Var.i(false);
                if (frameLayout.getParent() != null) {
                    frameLayout.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (a41Var.onClickListener != null) {
                    a41Var.setPressed(true);
                    return true;
                }
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && this.e) {
            if (!this.s) {
                if (Math.abs(this.f) > a41Var.getWidth() / 3.0f) {
                    float signum = Math.signum(this.f) * a41Var.getWidth();
                    float f = this.f;
                    a41Var.animate().translationX(signum).alpha(((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) < 0 && this.w) || ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0 && this.x) ? 0.0f : 1.0f).setDuration(200L).setInterpolator(cm.G).withEndAction(new iu(this, signum, b)).start();
                    this.e = false;
                    w41Var.i(true);
                    if (frameLayout.getParent() != null) {
                        frameLayout.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    if (a41Var.onClickListener != null) {
                        a41Var.setPressed(false);
                    }
                } else {
                    a41Var.animate().translationX(0.0f).alpha(1.0f).setDuration(200L).start();
                }
            }
            if (actionMasked == 1 && a41Var.isPressed() && (onClickListener = a41Var.onClickListener) != null && !this.r) {
                onClickListener.onClick(a41Var);
            }
            this.e = false;
            w41Var.i(true);
            if (frameLayout.getParent() != null) {
            }
            if (a41Var.onClickListener != null) {
            }
        }
        return true;
    }
}

// default package

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class m41 extends FrameLayout {
    public final /* synthetic */ w51 H;
    public final a51 a;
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
    public m41(w51 w51Var, a51 a51Var, FrameLayout frameLayout) {
        super(a51Var.getContext());
        this.H = w51Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = a51Var;
        GestureDetector gestureDetector = new GestureDetector(a51Var.getContext(), new l51(this, a51Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(a51Var);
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
        a51 a51Var = this.a;
        if (!z) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            Rect rect = this.b;
            a51Var.getHitRect(rect);
            if (!rect.contains((int) x, (int) y)) {
                return false;
            }
        }
        this.c.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        FrameLayout frameLayout = this.y;
        w51 w51Var = this.H;
        byte b = 1;
        if (actionMasked == 0) {
            if (!this.e && !this.s) {
                a51Var.animate().cancel();
                this.n = 0.0f;
                this.h = 0.0f;
                this.r = false;
                this.f = a51Var.getTranslationX();
                System.currentTimeMillis();
                w51 w51Var2 = a51Var.bulletin;
                this.d = w51Var2 == null || w51Var2.n;
                this.e = true;
                w51Var.i(false);
                if (frameLayout.getParent() != null) {
                    frameLayout.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (a51Var.onClickListener != null) {
                    a51Var.setPressed(true);
                    return true;
                }
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && this.e) {
            if (!this.s) {
                if (Math.abs(this.f) > a51Var.getWidth() / 3.0f) {
                    float signum = Math.signum(this.f) * a51Var.getWidth();
                    float f = this.f;
                    a51Var.animate().translationX(signum).alpha(((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) < 0 && this.w) || ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0 && this.x) ? 0.0f : 1.0f).setDuration(200L).setInterpolator(cn.G).withEndAction(new iv(this, signum, b)).start();
                    this.e = false;
                    w51Var.i(true);
                    if (frameLayout.getParent() != null) {
                        frameLayout.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    if (a51Var.onClickListener != null) {
                        a51Var.setPressed(false);
                    }
                } else {
                    a51Var.animate().translationX(0.0f).alpha(1.0f).setDuration(200L).start();
                }
            }
            if (actionMasked == 1 && a51Var.isPressed() && (onClickListener = a51Var.onClickListener) != null && !this.r) {
                onClickListener.onClick(a51Var);
            }
            this.e = false;
            w51Var.i(true);
            if (frameLayout.getParent() != null) {
            }
            if (a51Var.onClickListener != null) {
            }
        }
        return true;
    }
}

// default package

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class r21 extends FrameLayout {
    public final /* synthetic */ b41 E;
    public final f31 a;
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
    public r21(b41 b41Var, f31 f31Var, FrameLayout frameLayout) {
        super(f31Var.getContext());
        this.E = b41Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = f31Var;
        GestureDetector gestureDetector = new GestureDetector(f31Var.getContext(), new q31(this, f31Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(f31Var);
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
        f31 f31Var = this.a;
        if (!z) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            Rect rect = this.b;
            f31Var.getHitRect(rect);
            if (!rect.contains((int) x, (int) y)) {
                return false;
            }
        }
        this.c.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        FrameLayout frameLayout = this.y;
        b41 b41Var = this.E;
        byte b = 1;
        if (actionMasked == 0) {
            if (!this.e && !this.s) {
                f31Var.animate().cancel();
                this.n = 0.0f;
                this.h = 0.0f;
                this.r = false;
                this.f = f31Var.getTranslationX();
                System.currentTimeMillis();
                b41 b41Var2 = f31Var.bulletin;
                this.d = b41Var2 == null || b41Var2.n;
                this.e = true;
                b41Var.i(false);
                if (frameLayout.getParent() != null) {
                    frameLayout.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (f31Var.onClickListener != null) {
                    f31Var.setPressed(true);
                    return true;
                }
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && this.e) {
            if (!this.s) {
                if (Math.abs(this.f) > f31Var.getWidth() / 3.0f) {
                    float signum = Math.signum(this.f) * f31Var.getWidth();
                    float f = this.f;
                    f31Var.animate().translationX(signum).alpha(((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) < 0 && this.w) || ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0 && this.x) ? 0.0f : 1.0f).setDuration(200L).setInterpolator(bm.G).withEndAction(new gu(this, signum, b)).start();
                    this.e = false;
                    b41Var.i(true);
                    if (frameLayout.getParent() != null) {
                        frameLayout.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    if (f31Var.onClickListener != null) {
                        f31Var.setPressed(false);
                    }
                } else {
                    f31Var.animate().translationX(0.0f).alpha(1.0f).setDuration(200L).start();
                }
            }
            if (actionMasked == 1 && f31Var.isPressed() && (onClickListener = f31Var.onClickListener) != null && !this.r) {
                onClickListener.onClick(f31Var);
            }
            this.e = false;
            b41Var.i(true);
            if (frameLayout.getParent() != null) {
            }
            if (f31Var.onClickListener != null) {
            }
        }
        return true;
    }
}

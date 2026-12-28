// default package

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class e31 extends FrameLayout {
    public final /* synthetic */ n41 H;
    public final s31 a;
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
    public e31(n41 n41Var, s31 s31Var, FrameLayout frameLayout) {
        super(s31Var.getContext());
        this.H = n41Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = s31Var;
        GestureDetector gestureDetector = new GestureDetector(s31Var.getContext(), new c41(this, s31Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(s31Var);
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
        s31 s31Var = this.a;
        if (!z) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            Rect rect = this.b;
            s31Var.getHitRect(rect);
            if (!rect.contains((int) x, (int) y)) {
                return false;
            }
        }
        this.c.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        FrameLayout frameLayout = this.y;
        n41 n41Var = this.H;
        byte b = 1;
        if (actionMasked == 0) {
            if (!this.e && !this.s) {
                s31Var.animate().cancel();
                this.n = 0.0f;
                this.h = 0.0f;
                this.r = false;
                this.f = s31Var.getTranslationX();
                System.currentTimeMillis();
                n41 n41Var2 = s31Var.bulletin;
                this.d = n41Var2 == null || n41Var2.n;
                this.e = true;
                n41Var.i(false);
                if (frameLayout.getParent() != null) {
                    frameLayout.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (s31Var.onClickListener != null) {
                    s31Var.setPressed(true);
                    return true;
                }
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && this.e) {
            if (!this.s) {
                if (Math.abs(this.f) > s31Var.getWidth() / 3.0f) {
                    float signum = Math.signum(this.f) * s31Var.getWidth();
                    float f = this.f;
                    s31Var.animate().translationX(signum).alpha(((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) < 0 && this.w) || ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0 && this.x) ? 0.0f : 1.0f).setDuration(200L).setInterpolator(nm.G).withEndAction(new su(this, signum, b)).start();
                    this.e = false;
                    n41Var.i(true);
                    if (frameLayout.getParent() != null) {
                        frameLayout.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    if (s31Var.onClickListener != null) {
                        s31Var.setPressed(false);
                    }
                } else {
                    s31Var.animate().translationX(0.0f).alpha(1.0f).setDuration(200L).start();
                }
            }
            if (actionMasked == 1 && s31Var.isPressed() && (onClickListener = s31Var.onClickListener) != null && !this.r) {
                onClickListener.onClick(s31Var);
            }
            this.e = false;
            n41Var.i(true);
            if (frameLayout.getParent() != null) {
            }
            if (s31Var.onClickListener != null) {
            }
        }
        return true;
    }
}

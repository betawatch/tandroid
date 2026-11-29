// default package

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l21 extends FrameLayout {
    public final /* synthetic */ v31 E;
    public final z21 a;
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
    public l21(v31 v31Var, z21 z21Var, FrameLayout frameLayout) {
        super(z21Var.getContext());
        this.E = v31Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = z21Var;
        GestureDetector gestureDetector = new GestureDetector(z21Var.getContext(), new k31(this, z21Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(z21Var);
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
        z21 z21Var = this.a;
        if (!z) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            Rect rect = this.b;
            z21Var.getHitRect(rect);
            if (!rect.contains((int) x, (int) y)) {
                return false;
            }
        }
        this.c.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        FrameLayout frameLayout = this.y;
        v31 v31Var = this.E;
        byte b = 1;
        if (actionMasked == 0) {
            if (!this.e && !this.s) {
                z21Var.animate().cancel();
                this.n = 0.0f;
                this.h = 0.0f;
                this.r = false;
                this.f = z21Var.getTranslationX();
                System.currentTimeMillis();
                v31 v31Var2 = z21Var.bulletin;
                this.d = v31Var2 == null || v31Var2.n;
                this.e = true;
                v31Var.i(false);
                if (frameLayout.getParent() != null) {
                    frameLayout.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (z21Var.onClickListener != null) {
                    z21Var.setPressed(true);
                    return true;
                }
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && this.e) {
            if (!this.s) {
                if (Math.abs(this.f) > z21Var.getWidth() / 3.0f) {
                    float signum = Math.signum(this.f) * z21Var.getWidth();
                    float f = this.f;
                    z21Var.animate().translationX(signum).alpha(((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) < 0 && this.w) || ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0 && this.x) ? 0.0f : 1.0f).setDuration(200L).setInterpolator(hm.G).withEndAction(new iu(this, signum, b)).start();
                    this.e = false;
                    v31Var.i(true);
                    if (frameLayout.getParent() != null) {
                        frameLayout.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    if (z21Var.onClickListener != null) {
                        z21Var.setPressed(false);
                    }
                } else {
                    z21Var.animate().translationX(0.0f).alpha(1.0f).setDuration(200L).start();
                }
            }
            if (actionMasked == 1 && z21Var.isPressed() && (onClickListener = z21Var.onClickListener) != null && !this.r) {
                onClickListener.onClick(z21Var);
            }
            this.e = false;
            v31Var.i(true);
            if (frameLayout.getParent() != null) {
            }
            if (z21Var.onClickListener != null) {
            }
        }
        return true;
    }
}

// default package

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class u21 extends FrameLayout {
    public final /* synthetic */ e41 E;
    public final i31 a;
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
    public u21(e41 e41Var, i31 i31Var, FrameLayout frameLayout) {
        super(i31Var.getContext());
        this.E = e41Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = i31Var;
        GestureDetector gestureDetector = new GestureDetector(i31Var.getContext(), new t31(this, i31Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(i31Var);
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
        i31 i31Var = this.a;
        if (!z) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            Rect rect = this.b;
            i31Var.getHitRect(rect);
            if (!rect.contains((int) x, (int) y)) {
                return false;
            }
        }
        this.c.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        FrameLayout frameLayout = this.y;
        e41 e41Var = this.E;
        byte b = 1;
        if (actionMasked == 0) {
            if (!this.e && !this.s) {
                i31Var.animate().cancel();
                this.n = 0.0f;
                this.h = 0.0f;
                this.r = false;
                this.f = i31Var.getTranslationX();
                System.currentTimeMillis();
                e41 e41Var2 = i31Var.bulletin;
                this.d = e41Var2 == null || e41Var2.n;
                this.e = true;
                e41Var.i(false);
                if (frameLayout.getParent() != null) {
                    frameLayout.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (i31Var.onClickListener != null) {
                    i31Var.setPressed(true);
                    return true;
                }
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && this.e) {
            if (!this.s) {
                if (Math.abs(this.f) > i31Var.getWidth() / 3.0f) {
                    float signum = Math.signum(this.f) * i31Var.getWidth();
                    float f = this.f;
                    i31Var.animate().translationX(signum).alpha(((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) < 0 && this.w) || ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0 && this.x) ? 0.0f : 1.0f).setDuration(200L).setInterpolator(bm.G).withEndAction(new gu(this, signum, b)).start();
                    this.e = false;
                    e41Var.i(true);
                    if (frameLayout.getParent() != null) {
                        frameLayout.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    if (i31Var.onClickListener != null) {
                        i31Var.setPressed(false);
                    }
                } else {
                    i31Var.animate().translationX(0.0f).alpha(1.0f).setDuration(200L).start();
                }
            }
            if (actionMasked == 1 && i31Var.isPressed() && (onClickListener = i31Var.onClickListener) != null && !this.r) {
                onClickListener.onClick(i31Var);
            }
            this.e = false;
            e41Var.i(true);
            if (frameLayout.getParent() != null) {
            }
            if (i31Var.onClickListener != null) {
            }
        }
        return true;
    }
}

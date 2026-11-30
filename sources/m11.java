// default package

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class m11 extends FrameLayout {
    public final /* synthetic */ w21 E;
    public final a21 a;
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
    public m11(w21 w21Var, a21 a21Var, FrameLayout frameLayout) {
        super(a21Var.getContext());
        this.E = w21Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = a21Var;
        GestureDetector gestureDetector = new GestureDetector(a21Var.getContext(), new l21(this, a21Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(a21Var);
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
        a21 a21Var = this.a;
        if (!z) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            Rect rect = this.b;
            a21Var.getHitRect(rect);
            if (!rect.contains((int) x, (int) y)) {
                return false;
            }
        }
        this.c.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        FrameLayout frameLayout = this.y;
        w21 w21Var = this.E;
        byte b = 1;
        if (actionMasked == 0) {
            if (!this.e && !this.s) {
                a21Var.animate().cancel();
                this.n = 0.0f;
                this.h = 0.0f;
                this.r = false;
                this.f = a21Var.getTranslationX();
                System.currentTimeMillis();
                w21 w21Var2 = a21Var.bulletin;
                this.d = w21Var2 == null || w21Var2.n;
                this.e = true;
                w21Var.i(false);
                if (frameLayout.getParent() != null) {
                    frameLayout.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (a21Var.onClickListener != null) {
                    a21Var.setPressed(true);
                    return true;
                }
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && this.e) {
            if (!this.s) {
                if (Math.abs(this.f) > a21Var.getWidth() / 3.0f) {
                    float signum = Math.signum(this.f) * a21Var.getWidth();
                    float f = this.f;
                    a21Var.animate().translationX(signum).alpha(((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) < 0 && this.w) || ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0 && this.x) ? 0.0f : 1.0f).setDuration(200L).setInterpolator(gl.G).withEndAction(new ht(this, signum, b)).start();
                    this.e = false;
                    w21Var.i(true);
                    if (frameLayout.getParent() != null) {
                        frameLayout.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    if (a21Var.onClickListener != null) {
                        a21Var.setPressed(false);
                    }
                } else {
                    a21Var.animate().translationX(0.0f).alpha(1.0f).setDuration(200L).start();
                }
            }
            if (actionMasked == 1 && a21Var.isPressed() && (onClickListener = a21Var.onClickListener) != null && !this.r) {
                onClickListener.onClick(a21Var);
            }
            this.e = false;
            w21Var.i(true);
            if (frameLayout.getParent() != null) {
            }
            if (a21Var.onClickListener != null) {
            }
        }
        return true;
    }
}

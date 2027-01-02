// default package

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o21 extends FrameLayout {
    public final /* synthetic */ w31 H;
    public final c31 a;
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
    public o21(w31 w31Var, c31 c31Var, FrameLayout frameLayout) {
        super(c31Var.getContext());
        this.H = w31Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = c31Var;
        GestureDetector gestureDetector = new GestureDetector(c31Var.getContext(), new l31(this, c31Var, (byte) 0));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(c31Var);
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
        c31 c31Var = this.a;
        if (!z) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            Rect rect = this.b;
            c31Var.getHitRect(rect);
            if (!rect.contains((int) x, (int) y)) {
                return false;
            }
        }
        this.c.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        FrameLayout frameLayout = this.y;
        w31 w31Var = this.H;
        byte b = 1;
        if (actionMasked == 0) {
            if (!this.e && !this.s) {
                c31Var.animate().cancel();
                this.n = 0.0f;
                this.h = 0.0f;
                this.r = false;
                this.f = c31Var.getTranslationX();
                System.currentTimeMillis();
                w31 w31Var2 = c31Var.bulletin;
                this.d = w31Var2 == null || w31Var2.n;
                this.e = true;
                w31Var.i(false);
                if (frameLayout.getParent() != null) {
                    frameLayout.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (c31Var.onClickListener != null) {
                    c31Var.setPressed(true);
                    return true;
                }
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && this.e) {
            if (!this.s) {
                if (Math.abs(this.f) > c31Var.getWidth() / 3.0f) {
                    float signum = Math.signum(this.f) * c31Var.getWidth();
                    float f = this.f;
                    c31Var.animate().translationX(signum).alpha(((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) < 0 && this.w) || ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0 && this.x) ? 0.0f : 1.0f).setDuration(200L).setInterpolator(pm.G).withEndAction(new tu(this, signum, b)).start();
                    this.e = false;
                    w31Var.i(true);
                    if (frameLayout.getParent() != null) {
                        frameLayout.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    if (c31Var.onClickListener != null) {
                        c31Var.setPressed(false);
                    }
                } else {
                    c31Var.animate().translationX(0.0f).alpha(1.0f).setDuration(200L).start();
                }
            }
            if (actionMasked == 1 && c31Var.isPressed() && (onClickListener = c31Var.onClickListener) != null && !this.r) {
                onClickListener.onClick(c31Var);
            }
            this.e = false;
            w31Var.i(true);
            if (frameLayout.getParent() != null) {
            }
            if (c31Var.onClickListener != null) {
            }
        }
        return true;
    }
}

// default package

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class p21 extends FrameLayout {
    public final /* synthetic */ z31 E;
    public final d31 a;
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
    public p21(z31 z31Var, d31 d31Var, FrameLayout frameLayout) {
        super(d31Var.getContext());
        this.E = z31Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = d31Var;
        GestureDetector gestureDetector = new GestureDetector(d31Var.getContext(), new o31(this, d31Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(d31Var);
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
        d31 d31Var = this.a;
        if (!z) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            Rect rect = this.b;
            d31Var.getHitRect(rect);
            if (!rect.contains((int) x, (int) y)) {
                return false;
            }
        }
        this.c.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        FrameLayout frameLayout = this.y;
        z31 z31Var = this.E;
        byte b = 1;
        if (actionMasked == 0) {
            if (!this.e && !this.s) {
                d31Var.animate().cancel();
                this.n = 0.0f;
                this.h = 0.0f;
                this.r = false;
                this.f = d31Var.getTranslationX();
                System.currentTimeMillis();
                z31 z31Var2 = d31Var.bulletin;
                this.d = z31Var2 == null || z31Var2.n;
                this.e = true;
                z31Var.i(false);
                if (frameLayout.getParent() != null) {
                    frameLayout.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (d31Var.onClickListener != null) {
                    d31Var.setPressed(true);
                    return true;
                }
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && this.e) {
            if (!this.s) {
                if (Math.abs(this.f) > d31Var.getWidth() / 3.0f) {
                    float signum = Math.signum(this.f) * d31Var.getWidth();
                    float f = this.f;
                    d31Var.animate().translationX(signum).alpha(((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) < 0 && this.w) || ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0 && this.x) ? 0.0f : 1.0f).setDuration(200L).setInterpolator(ul.G).withEndAction(new au(this, signum, b)).start();
                    this.e = false;
                    z31Var.i(true);
                    if (frameLayout.getParent() != null) {
                        frameLayout.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    if (d31Var.onClickListener != null) {
                        d31Var.setPressed(false);
                    }
                } else {
                    d31Var.animate().translationX(0.0f).alpha(1.0f).setDuration(200L).start();
                }
            }
            if (actionMasked == 1 && d31Var.isPressed() && (onClickListener = d31Var.onClickListener) != null && !this.r) {
                onClickListener.onClick(d31Var);
            }
            this.e = false;
            z31Var.i(true);
            if (frameLayout.getParent() != null) {
            }
            if (d31Var.onClickListener != null) {
            }
        }
        return true;
    }
}

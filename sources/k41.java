// default package

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k41 extends FrameLayout {
    public final /* synthetic */ u51 H;
    public final y41 a;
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
    public k41(u51 u51Var, y41 y41Var, FrameLayout frameLayout) {
        super(y41Var.getContext());
        this.H = u51Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = y41Var;
        GestureDetector gestureDetector = new GestureDetector(y41Var.getContext(), new j51(this, y41Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(y41Var);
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
        y41 y41Var = this.a;
        if (!z) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            Rect rect = this.b;
            y41Var.getHitRect(rect);
            if (!rect.contains((int) x, (int) y)) {
                return false;
            }
        }
        this.c.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        FrameLayout frameLayout = this.y;
        u51 u51Var = this.H;
        byte b = 1;
        if (actionMasked == 0) {
            if (!this.e && !this.s) {
                y41Var.animate().cancel();
                this.n = 0.0f;
                this.h = 0.0f;
                this.r = false;
                this.f = y41Var.getTranslationX();
                System.currentTimeMillis();
                u51 u51Var2 = y41Var.bulletin;
                this.d = u51Var2 == null || u51Var2.n;
                this.e = true;
                u51Var.i(false);
                if (frameLayout.getParent() != null) {
                    frameLayout.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (y41Var.onClickListener != null) {
                    y41Var.setPressed(true);
                    return true;
                }
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && this.e) {
            if (!this.s) {
                if (Math.abs(this.f) > y41Var.getWidth() / 3.0f) {
                    float signum = Math.signum(this.f) * y41Var.getWidth();
                    float f = this.f;
                    y41Var.animate().translationX(signum).alpha(((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) < 0 && this.w) || ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0 && this.x) ? 0.0f : 1.0f).setDuration(200L).setInterpolator(cn.G).withEndAction(new iv(this, signum, b)).start();
                    this.e = false;
                    u51Var.i(true);
                    if (frameLayout.getParent() != null) {
                        frameLayout.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    if (y41Var.onClickListener != null) {
                        y41Var.setPressed(false);
                    }
                } else {
                    y41Var.animate().translationX(0.0f).alpha(1.0f).setDuration(200L).start();
                }
            }
            if (actionMasked == 1 && y41Var.isPressed() && (onClickListener = y41Var.onClickListener) != null && !this.r) {
                onClickListener.onClick(y41Var);
            }
            this.e = false;
            u51Var.i(true);
            if (frameLayout.getParent() != null) {
            }
            if (y41Var.onClickListener != null) {
            }
        }
        return true;
    }
}

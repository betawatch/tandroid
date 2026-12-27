// default package

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g41 extends FrameLayout {
    public final /* synthetic */ q51 H;
    public final u41 a;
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
    public g41(q51 q51Var, u41 u41Var, FrameLayout frameLayout) {
        super(u41Var.getContext());
        this.H = q51Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = u41Var;
        GestureDetector gestureDetector = new GestureDetector(u41Var.getContext(), new f51(this, u41Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(u41Var);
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
        u41 u41Var = this.a;
        if (!z) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            Rect rect = this.b;
            u41Var.getHitRect(rect);
            if (!rect.contains((int) x, (int) y)) {
                return false;
            }
        }
        this.c.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        FrameLayout frameLayout = this.y;
        q51 q51Var = this.H;
        byte b = 1;
        if (actionMasked == 0) {
            if (!this.e && !this.s) {
                u41Var.animate().cancel();
                this.n = 0.0f;
                this.h = 0.0f;
                this.r = false;
                this.f = u41Var.getTranslationX();
                System.currentTimeMillis();
                q51 q51Var2 = u41Var.bulletin;
                this.d = q51Var2 == null || q51Var2.n;
                this.e = true;
                q51Var.i(false);
                if (frameLayout.getParent() != null) {
                    frameLayout.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (u41Var.onClickListener != null) {
                    u41Var.setPressed(true);
                    return true;
                }
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && this.e) {
            if (!this.s) {
                if (Math.abs(this.f) > u41Var.getWidth() / 3.0f) {
                    float signum = Math.signum(this.f) * u41Var.getWidth();
                    float f = this.f;
                    u41Var.animate().translationX(signum).alpha(((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) < 0 && this.w) || ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0 && this.x) ? 0.0f : 1.0f).setDuration(200L).setInterpolator(an.G).withEndAction(new gv(this, signum, b)).start();
                    this.e = false;
                    q51Var.i(true);
                    if (frameLayout.getParent() != null) {
                        frameLayout.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    if (u41Var.onClickListener != null) {
                        u41Var.setPressed(false);
                    }
                } else {
                    u41Var.animate().translationX(0.0f).alpha(1.0f).setDuration(200L).start();
                }
            }
            if (actionMasked == 1 && u41Var.isPressed() && (onClickListener = u41Var.onClickListener) != null && !this.r) {
                onClickListener.onClick(u41Var);
            }
            this.e = false;
            q51Var.i(true);
            if (frameLayout.getParent() != null) {
            }
            if (u41Var.onClickListener != null) {
            }
        }
        return true;
    }
}

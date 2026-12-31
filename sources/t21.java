// default package

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class t21 extends FrameLayout {
    public final /* synthetic */ c41 H;
    public final h31 a;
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
    public t21(c41 c41Var, h31 h31Var, FrameLayout frameLayout) {
        super(h31Var.getContext());
        this.H = c41Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = h31Var;
        GestureDetector gestureDetector = new GestureDetector(h31Var.getContext(), new r31(this, h31Var, (byte) 0));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(h31Var);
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
        h31 h31Var = this.a;
        if (!z) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            Rect rect = this.b;
            h31Var.getHitRect(rect);
            if (!rect.contains((int) x, (int) y)) {
                return false;
            }
        }
        this.c.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        FrameLayout frameLayout = this.y;
        c41 c41Var = this.H;
        byte b = 1;
        if (actionMasked == 0) {
            if (!this.e && !this.s) {
                h31Var.animate().cancel();
                this.n = 0.0f;
                this.h = 0.0f;
                this.r = false;
                this.f = h31Var.getTranslationX();
                System.currentTimeMillis();
                c41 c41Var2 = h31Var.bulletin;
                this.d = c41Var2 == null || c41Var2.n;
                this.e = true;
                c41Var.i(false);
                if (frameLayout.getParent() != null) {
                    frameLayout.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (h31Var.onClickListener != null) {
                    h31Var.setPressed(true);
                    return true;
                }
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && this.e) {
            if (!this.s) {
                if (Math.abs(this.f) > h31Var.getWidth() / 3.0f) {
                    float signum = Math.signum(this.f) * h31Var.getWidth();
                    float f = this.f;
                    h31Var.animate().translationX(signum).alpha(((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) < 0 && this.w) || ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0 && this.x) ? 0.0f : 1.0f).setDuration(200L).setInterpolator(pm.G).withEndAction(new tu(this, signum, b)).start();
                    this.e = false;
                    c41Var.i(true);
                    if (frameLayout.getParent() != null) {
                        frameLayout.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    if (h31Var.onClickListener != null) {
                        h31Var.setPressed(false);
                    }
                } else {
                    h31Var.animate().translationX(0.0f).alpha(1.0f).setDuration(200L).start();
                }
            }
            if (actionMasked == 1 && h31Var.isPressed() && (onClickListener = h31Var.onClickListener) != null && !this.r) {
                onClickListener.onClick(h31Var);
            }
            this.e = false;
            c41Var.i(true);
            if (frameLayout.getParent() != null) {
            }
            if (h31Var.onClickListener != null) {
            }
        }
        return true;
    }
}

// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lc1 extends qv3 {
    public xm0 W;
    public jm0 a0;
    public final /* synthetic */ wqb b0;
    public final /* synthetic */ tm0 c0;
    public final /* synthetic */ rc1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc1(rc1 rc1Var, Context context, rpa rpaVar, int i, f73 f73Var, wqb wqbVar, tm0 tm0Var) {
        super(context, rpaVar, null, i, true, f73Var);
        this.d0 = rc1Var;
        this.b0 = wqbVar;
        this.c0 = tm0Var;
    }

    @Override // qv3
    public final boolean b() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        rc1 rc1Var = this.d0;
        if ((rc1Var instanceof bd1) && ((bd1) rc1Var).O1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // qv3
    public final void f() {
        super.f();
        t34 emojiView = getEmojiView();
        if (emojiView != null) {
            rc1 rc1Var = this.d0;
            if (rc1Var.getEditTextStyle() == 2 || rc1Var.getEditTextStyle() == 3) {
                emojiView.x0 = false;
                emojiView.x2 = false;
                emojiView.setShouldDrawBackground(false);
                if (rc1Var instanceof vc1) {
                    emojiView.setPadding(0, 0, 0, hm.n);
                    emojiView.c = 3;
                }
                emojiView.updateColors();
            }
        }
        if (emojiView != null) {
            emojiView.L2 = true;
            emojiView.setClipToOutline(true);
            emojiView.setOutlineProvider(new yj((byte) 1));
        }
    }

    @Override // qv3
    public final void g(Canvas canvas, mv3 mv3Var) {
        Bitmap bitmap;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        View view = mv3Var;
        rc1 rc1Var = this.d0;
        tgb tgbVar = rc1Var.d;
        RectF rectF = rc1Var.z0;
        rectF.set(0.0f, 0.0f, view.getWidth(), hm.L(29.0f) + view.getHeight());
        if (rc1Var.h0 != null) {
            if (this.a0 == null) {
                if (Build.VERSION.SDK_INT < 31 || (rootWindowInsets = getRootWindowInsets()) == null) {
                    i = 0;
                    i2 = 0;
                } else {
                    RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(3);
                    RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(2);
                    i2 = roundedCorner == null ? 0 : roundedCorner.getRadius();
                    i = roundedCorner2 == null ? 0 : roundedCorner2.getRadius();
                }
                jm0 c = rc1Var.h0.c(view, null, false);
                c.q(swd.i(this.b0));
                this.a0 = c;
                c.u(hm.L(29.0f), hm.L(29.0f), i, i2, true);
                jm0 jm0Var = this.a0;
                jm0Var.U = true;
                jm0Var.v(hm.L(32.0f));
                jm0 jm0Var2 = this.a0;
                jm0Var2.S.g = 0.4f;
                jm0Var2.o();
            }
            Rect rect = hm.Q;
            rectF.round(rect);
            this.a0.setBounds(rect);
            this.a0.draw(canvas);
            return;
        }
        if (rc1Var.g()) {
            xm0 xm0Var = this.W;
            if (xm0Var == null) {
                xm0Var = new xm0(this.c0, view, 7, false);
                this.W = xm0Var;
            }
            rc1Var.h(xm0Var, canvas, rc1Var.z0, hm.L(29.0f), false, 0.0f, -view.getY(), false);
            tgbVar.m = hm.L(29.0f);
            tgbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, hm.L(29.0f) + ((int) rectF.bottom));
            tgbVar.draw(canvas);
            return;
        }
        Paint paint = rc1Var.e;
        FrameLayout frameLayout = rc1Var.K;
        if (rc1Var.o0 > 0.0f && rc1Var.u0 != null && rc1Var.s0 != null && (bitmap = rc1Var.r0) != null && !bitmap.isRecycled()) {
            rc1Var.t0.reset();
            rc1Var.t0.postScale(frameLayout.getWidth() / rc1Var.r0.getWidth(), frameLayout.getHeight() / rc1Var.r0.getHeight());
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i3 = 0; i3 < 8 && view != null; i3++) {
                f += view.getX();
                f2 += view.getY();
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            rc1Var.t0.postTranslate(-f, -f2);
            rc1Var.s0.setLocalMatrix(rc1Var.t0);
            rc1Var.u0.setAlpha((int) (rc1Var.o0 * 255.0f * 0.95f));
            canvas.drawRoundRect(rectF, 0.0f, 0.0f, rc1Var.u0);
        }
        paint.setAlpha((int) (rc1Var.u0 == null ? 128.0f : hm.U1(rc1Var.o0, 128, op7.i2) * 0.95f));
        canvas.drawRoundRect(rectF, 0.0f, 0.0f, paint);
    }

    @Override // qv3
    public final void p() {
        this.d0.M.a();
    }

    @Override // qv3
    public final void q(int i, int i2) {
        this.d0.s(i, i2);
    }

    @Override // qv3
    public final boolean t(int i) {
        rc1 rc1Var = this.d0;
        lc1 lc1Var = rc1Var.f;
        ObjectAnimator objectAnimator = rc1Var.g0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == rc1Var.c0) {
            return false;
        }
        rc1Var.invalidate();
        if (!rc1Var.a0) {
            return true;
        }
        rc1Var.a0 = false;
        if (rc1Var.b0 == i) {
            return true;
        }
        ObjectAnimator objectAnimator2 = rc1Var.g0;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && i == rc1Var.c0) {
            return true;
        }
        ObjectAnimator objectAnimator3 = rc1Var.g0;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        lc1Var.getEditText().setScrollY(rc1Var.b0);
        gv3 editText = lc1Var.getEditText();
        int i2 = rc1Var.b0;
        rc1Var.c0 = i;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
        rc1Var.g0 = ofInt;
        ofInt.setDuration(240L);
        rc1Var.g0.setInterpolator(r53.h);
        rc1Var.g0.addListener(new c91((Object) this, (byte) 2));
        rc1Var.g0.start();
        return false;
    }

    @Override // qv3
    public final void u() {
        this.d0.M.e = true;
    }

    @Override // qv3
    public final void y() {
        this.d0.M.a();
    }
}

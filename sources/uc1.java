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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uc1 extends vw3 {
    public gn0 d0;
    public rm0 e0;
    public final /* synthetic */ ewb f0;
    public final /* synthetic */ cn0 g0;
    public final /* synthetic */ ad1 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc1(ad1 ad1Var, Context context, bva bvaVar, int i, e83 e83Var, ewb ewbVar, cn0 cn0Var) {
        super(context, bvaVar, null, i, true, e83Var);
        this.h0 = ad1Var;
        this.f0 = ewbVar;
        this.g0 = cn0Var;
    }

    @Override // vw3
    public final void C() {
        this.h0.M.a();
    }

    @Override // vw3
    public final boolean b() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ad1 ad1Var = this.h0;
        if ((ad1Var instanceof jd1) && ((jd1) ad1Var).O1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // vw3
    public final void g() {
        super.g();
        y44 emojiView = getEmojiView();
        if (emojiView != null) {
            ad1 ad1Var = this.h0;
            if (ad1Var.getEditTextStyle() == 2 || ad1Var.getEditTextStyle() == 3) {
                emojiView.x0 = false;
                emojiView.x2 = false;
                emojiView.setShouldDrawBackground(false);
                if (ad1Var instanceof ed1) {
                    emojiView.setPadding(0, 0, 0, am.n);
                    emojiView.c = 3;
                }
                emojiView.updateColors();
            }
        }
        if (emojiView != null) {
            emojiView.L2 = true;
            emojiView.setClipToOutline(true);
            emojiView.setOutlineProvider(new rj((byte) 1));
        }
    }

    @Override // vw3
    public final void h(Canvas canvas, qw3 qw3Var) {
        Bitmap bitmap;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        View view = qw3Var;
        ad1 ad1Var = this.h0;
        bmb bmbVar = ad1Var.d;
        RectF rectF = ad1Var.z0;
        rectF.set(0.0f, 0.0f, view.getWidth(), am.M(29.0f) + view.getHeight());
        if (ad1Var.h0 != null) {
            if (this.e0 == null) {
                if (Build.VERSION.SDK_INT < 31 || (rootWindowInsets = getRootWindowInsets()) == null) {
                    i = 0;
                    i2 = 0;
                } else {
                    RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(3);
                    RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(2);
                    i2 = roundedCorner == null ? 0 : roundedCorner.getRadius();
                    i = roundedCorner2 == null ? 0 : roundedCorner2.getRadius();
                }
                rm0 c = ad1Var.h0.c(view, null, false);
                c.q(o2e.i(this.f0));
                this.e0 = c;
                c.u(am.M(29.0f), am.M(29.0f), i, i2, true);
                rm0 rm0Var = this.e0;
                rm0Var.V = true;
                rm0Var.v(am.M(32.0f));
                rm0 rm0Var2 = this.e0;
                rm0Var2.T.g = 0.4f;
                rm0Var2.o();
            }
            Rect rect = am.Q;
            rectF.round(rect);
            this.e0.setBounds(rect);
            this.e0.draw(canvas);
            return;
        }
        if (ad1Var.g()) {
            gn0 gn0Var = this.d0;
            if (gn0Var == null) {
                gn0Var = new gn0(this.g0, view, 7, false);
                this.d0 = gn0Var;
            }
            ad1Var.h(gn0Var, canvas, ad1Var.z0, am.M(29.0f), false, 0.0f, -view.getY(), false);
            bmbVar.m = am.M(29.0f);
            bmbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, am.M(29.0f) + ((int) rectF.bottom));
            bmbVar.draw(canvas);
            return;
        }
        Paint paint = ad1Var.e;
        FrameLayout frameLayout = ad1Var.K;
        if (ad1Var.o0 > 0.0f && ad1Var.u0 != null && ad1Var.s0 != null && (bitmap = ad1Var.r0) != null && !bitmap.isRecycled()) {
            ad1Var.t0.reset();
            ad1Var.t0.postScale(frameLayout.getWidth() / ad1Var.r0.getWidth(), frameLayout.getHeight() / ad1Var.r0.getHeight());
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i3 = 0; i3 < 8 && view != null; i3++) {
                f += view.getX();
                f2 += view.getY();
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            ad1Var.t0.postTranslate(-f, -f2);
            ad1Var.s0.setLocalMatrix(ad1Var.t0);
            ad1Var.u0.setAlpha((int) (ad1Var.o0 * 255.0f * 0.95f));
            canvas.drawRoundRect(rectF, 0.0f, 0.0f, ad1Var.u0);
        }
        paint.setAlpha((int) (ad1Var.u0 == null ? 128.0f : am.X1(ad1Var.o0, 128, ru7.i2) * 0.95f));
        canvas.drawRoundRect(rectF, 0.0f, 0.0f, paint);
    }

    @Override // vw3
    public final void r() {
        this.h0.M.a();
    }

    @Override // vw3
    public final void t(int i, int i2) {
        this.h0.s(i, i2);
    }

    @Override // vw3
    public final boolean w(int i) {
        ad1 ad1Var = this.h0;
        uc1 uc1Var = ad1Var.f;
        ObjectAnimator objectAnimator = ad1Var.g0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == ad1Var.c0) {
            return false;
        }
        ad1Var.invalidate();
        if (!ad1Var.a0) {
            return true;
        }
        ad1Var.a0 = false;
        if (ad1Var.b0 == i) {
            return true;
        }
        ObjectAnimator objectAnimator2 = ad1Var.g0;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && i == ad1Var.c0) {
            return true;
        }
        ObjectAnimator objectAnimator3 = ad1Var.g0;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        uc1Var.getEditText().setScrollY(ad1Var.b0);
        hw3 editText = uc1Var.getEditText();
        int i2 = ad1Var.b0;
        ad1Var.c0 = i;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
        ad1Var.g0 = ofInt;
        ofInt.setDuration(240L);
        ad1Var.g0.setInterpolator(r63.h);
        ad1Var.g0.addListener(new l91((Object) this, (byte) 2));
        ad1Var.g0.start();
        return false;
    }

    @Override // vw3
    public final void x() {
        this.h0.M.e = true;
    }
}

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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pc1 extends tw3 {
    public an0 d0;
    public lm0 e0;
    public final /* synthetic */ nvb f0;
    public final /* synthetic */ wm0 g0;
    public final /* synthetic */ vc1 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc1(vc1 vc1Var, Context context, kua kuaVar, int i, b83 b83Var, nvb nvbVar, wm0 wm0Var) {
        super(context, kuaVar, null, i, true, b83Var);
        this.h0 = vc1Var;
        this.f0 = nvbVar;
        this.g0 = wm0Var;
    }

    @Override // tw3
    public final void C() {
        this.h0.M.a();
    }

    @Override // tw3
    public final boolean b() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        vc1 vc1Var = this.h0;
        if ((vc1Var instanceof ed1) && ((ed1) vc1Var).O1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // tw3
    public final void g() {
        super.g();
        w44 emojiView = getEmojiView();
        if (emojiView != null) {
            vc1 vc1Var = this.h0;
            if (vc1Var.getEditTextStyle() == 2 || vc1Var.getEditTextStyle() == 3) {
                emojiView.x0 = false;
                emojiView.x2 = false;
                emojiView.setShouldDrawBackground(false);
                if (vc1Var instanceof zc1) {
                    emojiView.setPadding(0, 0, 0, ul.n);
                    emojiView.c = 3;
                }
                emojiView.updateColors();
            }
        }
        if (emojiView != null) {
            emojiView.L2 = true;
            emojiView.setClipToOutline(true);
            emojiView.setOutlineProvider(new mj((byte) 1));
        }
    }

    @Override // tw3
    public final void h(Canvas canvas, nw3 nw3Var) {
        Bitmap bitmap;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        View view = nw3Var;
        vc1 vc1Var = this.h0;
        klb klbVar = vc1Var.d;
        RectF rectF = vc1Var.z0;
        rectF.set(0.0f, 0.0f, view.getWidth(), ul.M(29.0f) + view.getHeight());
        if (vc1Var.h0 != null) {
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
                lm0 c = vc1Var.h0.c(view, null, false);
                c.q(c2e.i(this.f0));
                this.e0 = c;
                c.u(ul.M(29.0f), ul.M(29.0f), i, i2, true);
                lm0 lm0Var = this.e0;
                lm0Var.V = true;
                lm0Var.v(ul.M(32.0f));
                lm0 lm0Var2 = this.e0;
                lm0Var2.T.g = 0.4f;
                lm0Var2.o();
            }
            Rect rect = ul.Q;
            rectF.round(rect);
            this.e0.setBounds(rect);
            this.e0.draw(canvas);
            return;
        }
        if (vc1Var.g()) {
            an0 an0Var = this.d0;
            if (an0Var == null) {
                an0Var = new an0(this.g0, view, 7, false);
                this.d0 = an0Var;
            }
            vc1Var.h(an0Var, canvas, vc1Var.z0, ul.M(29.0f), false, 0.0f, -view.getY(), false);
            klbVar.m = ul.M(29.0f);
            klbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, ul.M(29.0f) + ((int) rectF.bottom));
            klbVar.draw(canvas);
            return;
        }
        Paint paint = vc1Var.e;
        FrameLayout frameLayout = vc1Var.K;
        if (vc1Var.o0 > 0.0f && vc1Var.u0 != null && vc1Var.s0 != null && (bitmap = vc1Var.r0) != null && !bitmap.isRecycled()) {
            vc1Var.t0.reset();
            vc1Var.t0.postScale(frameLayout.getWidth() / vc1Var.r0.getWidth(), frameLayout.getHeight() / vc1Var.r0.getHeight());
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i3 = 0; i3 < 8 && view != null; i3++) {
                f += view.getX();
                f2 += view.getY();
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            vc1Var.t0.postTranslate(-f, -f2);
            vc1Var.s0.setLocalMatrix(vc1Var.t0);
            vc1Var.u0.setAlpha((int) (vc1Var.o0 * 255.0f * 0.95f));
            canvas.drawRoundRect(rectF, 0.0f, 0.0f, vc1Var.u0);
        }
        paint.setAlpha((int) (vc1Var.u0 == null ? 128.0f : ul.W1(vc1Var.o0, 128, yt7.i2) * 0.95f));
        canvas.drawRoundRect(rectF, 0.0f, 0.0f, paint);
    }

    @Override // tw3
    public final void r() {
        this.h0.M.a();
    }

    @Override // tw3
    public final void t(int i, int i2) {
        this.h0.s(i, i2);
    }

    @Override // tw3
    public final boolean w(int i) {
        vc1 vc1Var = this.h0;
        pc1 pc1Var = vc1Var.f;
        ObjectAnimator objectAnimator = vc1Var.g0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == vc1Var.c0) {
            return false;
        }
        vc1Var.invalidate();
        if (!vc1Var.a0) {
            return true;
        }
        vc1Var.a0 = false;
        if (vc1Var.b0 == i) {
            return true;
        }
        ObjectAnimator objectAnimator2 = vc1Var.g0;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && i == vc1Var.c0) {
            return true;
        }
        ObjectAnimator objectAnimator3 = vc1Var.g0;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        pc1Var.getEditText().setScrollY(vc1Var.b0);
        fw3 editText = pc1Var.getEditText();
        int i2 = vc1Var.b0;
        vc1Var.c0 = i;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
        vc1Var.g0 = ofInt;
        ofInt.setDuration(240L);
        vc1Var.g0.setInterpolator(n63.h);
        vc1Var.g0.addListener(new f91((Object) this, (byte) 2));
        vc1Var.g0.start();
        return false;
    }

    @Override // tw3
    public final void x() {
        this.h0.M.e = true;
    }
}

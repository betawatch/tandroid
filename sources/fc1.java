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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fc1 extends zu3 {
    public on0 g0;
    public zm0 h0;
    public final /* synthetic */ ave i0;
    public final /* synthetic */ kn0 j0;
    public final /* synthetic */ kc1 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc1(kc1 kc1Var, Context context, gla glaVar, int i, e53 e53Var, ave aveVar, kn0 kn0Var) {
        super(context, glaVar, null, i, true, e53Var);
        this.k0 = kc1Var;
        this.i0 = aveVar;
        this.j0 = kn0Var;
    }

    @Override // zu3
    public final void C() {
        this.k0.P.a();
    }

    @Override // zu3
    public final boolean b() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        kc1 kc1Var = this.k0;
        if ((kc1Var instanceof uc1) && ((uc1) kc1Var).R1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // zu3
    public final void g() {
        super.g();
        d24 emojiView = getEmojiView();
        if (emojiView != null) {
            kc1 kc1Var = this.k0;
            if (kc1Var.getEditTextStyle() == 2 || kc1Var.getEditTextStyle() == 3) {
                emojiView.A0 = false;
                emojiView.z2 = false;
                emojiView.setShouldDrawBackground(false);
                if (kc1Var instanceof oc1) {
                    emojiView.setPadding(0, 0, 0, pm.n);
                    emojiView.c = 3;
                }
                emojiView.updateColors();
            }
        }
        if (emojiView != null) {
            emojiView.N2 = true;
            emojiView.setClipToOutline(true);
            emojiView.setOutlineProvider(new jk((byte) 1));
        }
    }

    @Override // zu3
    public final void h(Canvas canvas, vu3 vu3Var) {
        Bitmap bitmap;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        View view = vu3Var;
        kc1 kc1Var = this.k0;
        gbb gbbVar = kc1Var.d;
        RectF rectF = kc1Var.C0;
        rectF.set(0.0f, 0.0f, view.getWidth(), pm.M(29.0f) + view.getHeight());
        if (kc1Var.k0 != null) {
            if (this.h0 == null) {
                if (Build.VERSION.SDK_INT < 31 || (rootWindowInsets = getRootWindowInsets()) == null) {
                    i = 0;
                    i2 = 0;
                } else {
                    RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(3);
                    RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(2);
                    i2 = roundedCorner == null ? 0 : roundedCorner.getRadius();
                    i = roundedCorner2 == null ? 0 : roundedCorner2.getRadius();
                }
                zm0 c = kc1Var.k0.c(view, null, false);
                c.q(n3h.i(this.i0));
                this.h0 = c;
                c.u(pm.M(29.0f), pm.M(29.0f), i, i2, true);
                zm0 zm0Var = this.h0;
                zm0Var.X = true;
                zm0Var.v(pm.M(32.0f));
                zm0 zm0Var2 = this.h0;
                zm0Var2.V.g = 0.4f;
                zm0Var2.o();
            }
            Rect rect = pm.Q;
            rectF.round(rect);
            this.h0.setBounds(rect);
            this.h0.draw(canvas);
            return;
        }
        if (kc1Var.g()) {
            on0 on0Var = this.g0;
            if (on0Var == null) {
                on0Var = new on0(this.j0, view, 7, false);
                this.g0 = on0Var;
            }
            kc1Var.h(on0Var, canvas, kc1Var.C0, pm.M(29.0f), false, 0.0f, -view.getY(), false);
            gbbVar.m = pm.M(29.0f);
            gbbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, pm.M(29.0f) + ((int) rectF.bottom));
            gbbVar.draw(canvas);
            return;
        }
        Paint paint = kc1Var.e;
        FrameLayout frameLayout = kc1Var.N;
        if (kc1Var.r0 > 0.0f && kc1Var.x0 != null && kc1Var.v0 != null && (bitmap = kc1Var.u0) != null && !bitmap.isRecycled()) {
            kc1Var.w0.reset();
            kc1Var.w0.postScale(frameLayout.getWidth() / kc1Var.u0.getWidth(), frameLayout.getHeight() / kc1Var.u0.getHeight());
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i3 = 0; i3 < 8 && view != null; i3++) {
                f += view.getX();
                f2 += view.getY();
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            kc1Var.w0.postTranslate(-f, -f2);
            kc1Var.v0.setLocalMatrix(kc1Var.w0);
            kc1Var.x0.setAlpha((int) (kc1Var.r0 * 255.0f * 0.95f));
            canvas.drawRoundRect(rectF, 0.0f, 0.0f, kc1Var.x0);
        }
        paint.setAlpha((int) (kc1Var.x0 == null ? 128.0f : pm.Y1(kc1Var.r0, 128, jq7.i2) * 0.95f));
        canvas.drawRoundRect(rectF, 0.0f, 0.0f, paint);
    }

    @Override // zu3
    public final void r() {
        this.k0.P.a();
    }

    @Override // zu3
    public final void t(int i, int i2) {
        this.k0.s(i, i2);
    }

    @Override // zu3
    public final boolean w(int i) {
        kc1 kc1Var = this.k0;
        fc1 fc1Var = kc1Var.f;
        ObjectAnimator objectAnimator = kc1Var.j0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == kc1Var.f0) {
            return false;
        }
        kc1Var.invalidate();
        if (!kc1Var.d0) {
            return true;
        }
        kc1Var.d0 = false;
        if (kc1Var.e0 == i) {
            return true;
        }
        ObjectAnimator objectAnimator2 = kc1Var.j0;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && i == kc1Var.f0) {
            return true;
        }
        ObjectAnimator objectAnimator3 = kc1Var.j0;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        fc1Var.getEditText().setScrollY(kc1Var.e0);
        ou3 editText = fc1Var.getEditText();
        int i2 = kc1Var.e0;
        kc1Var.f0 = i;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
        kc1Var.j0 = ofInt;
        ofInt.setDuration(240L);
        kc1Var.j0.setInterpolator(q33.h);
        kc1Var.j0.addListener(new cz0(this, (byte) 3));
        kc1Var.j0.start();
        return false;
    }

    @Override // zu3
    public final void x() {
        this.k0.P.e = true;
    }
}

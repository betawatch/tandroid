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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class kc1 extends ow3 {
    public vm0 d0;
    public hm0 e0;
    public final /* synthetic */ stb f0;
    public final /* synthetic */ rm0 g0;
    public final /* synthetic */ qc1 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc1(qc1 qc1Var, Context context, psa psaVar, int i, x73 x73Var, stb stbVar, rm0 rm0Var) {
        super(context, psaVar, null, i, true, x73Var);
        this.h0 = qc1Var;
        this.f0 = stbVar;
        this.g0 = rm0Var;
    }

    @Override // ow3
    public final void C() {
        this.h0.M.a();
    }

    @Override // ow3
    public final boolean b() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        qc1 qc1Var = this.h0;
        if ((qc1Var instanceof zc1) && ((zc1) qc1Var).O1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // ow3
    public final void g() {
        super.g();
        s44 emojiView = getEmojiView();
        if (emojiView != null) {
            qc1 qc1Var = this.h0;
            if (qc1Var.getEditTextStyle() == 2 || qc1Var.getEditTextStyle() == 3) {
                emojiView.x0 = false;
                emojiView.x2 = false;
                emojiView.setShouldDrawBackground(false);
                if (qc1Var instanceof uc1) {
                    emojiView.setPadding(0, 0, 0, pl.n);
                    emojiView.c = 3;
                }
                emojiView.updateColors();
            }
        }
        if (emojiView != null) {
            emojiView.L2 = true;
            emojiView.setClipToOutline(true);
            emojiView.setOutlineProvider(new gj((byte) 1));
        }
    }

    @Override // ow3
    public final void h(Canvas canvas, iw3 iw3Var) {
        Bitmap bitmap;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        View view = iw3Var;
        qc1 qc1Var = this.h0;
        pjb pjbVar = qc1Var.d;
        RectF rectF = qc1Var.z0;
        rectF.set(0.0f, 0.0f, view.getWidth(), pl.M(29.0f) + view.getHeight());
        if (qc1Var.h0 != null) {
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
                hm0 c = qc1Var.h0.c(view, null, false);
                c.q(h0e.i(this.f0));
                this.e0 = c;
                c.u(pl.M(29.0f), pl.M(29.0f), i, i2, true);
                hm0 hm0Var = this.e0;
                hm0Var.U = true;
                hm0Var.v(pl.M(32.0f));
                hm0 hm0Var2 = this.e0;
                hm0Var2.S.g = 0.4f;
                hm0Var2.o();
            }
            Rect rect = pl.Q;
            rectF.round(rect);
            this.e0.setBounds(rect);
            this.e0.draw(canvas);
            return;
        }
        if (qc1Var.g()) {
            vm0 vm0Var = this.d0;
            if (vm0Var == null) {
                vm0Var = new vm0(this.g0, view, 7, false);
                this.d0 = vm0Var;
            }
            qc1Var.h(vm0Var, canvas, qc1Var.z0, pl.M(29.0f), false, 0.0f, -view.getY(), false);
            pjbVar.m = pl.M(29.0f);
            pjbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, pl.M(29.0f) + ((int) rectF.bottom));
            pjbVar.draw(canvas);
            return;
        }
        Paint paint = qc1Var.e;
        FrameLayout frameLayout = qc1Var.K;
        if (qc1Var.o0 > 0.0f && qc1Var.u0 != null && qc1Var.s0 != null && (bitmap = qc1Var.r0) != null && !bitmap.isRecycled()) {
            qc1Var.t0.reset();
            qc1Var.t0.postScale(frameLayout.getWidth() / qc1Var.r0.getWidth(), frameLayout.getHeight() / qc1Var.r0.getHeight());
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i3 = 0; i3 < 8 && view != null; i3++) {
                f += view.getX();
                f2 += view.getY();
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            qc1Var.t0.postTranslate(-f, -f2);
            qc1Var.s0.setLocalMatrix(qc1Var.t0);
            qc1Var.u0.setAlpha((int) (qc1Var.o0 * 255.0f * 0.95f));
            canvas.drawRoundRect(rectF, 0.0f, 0.0f, qc1Var.u0);
        }
        paint.setAlpha((int) (qc1Var.u0 == null ? 128.0f : pl.W1(qc1Var.o0, 128, es7.i2) * 0.95f));
        canvas.drawRoundRect(rectF, 0.0f, 0.0f, paint);
    }

    @Override // ow3
    public final void r() {
        this.h0.M.a();
    }

    @Override // ow3
    public final void t(int i, int i2) {
        this.h0.s(i, i2);
    }

    @Override // ow3
    public final boolean w(int i) {
        qc1 qc1Var = this.h0;
        kc1 kc1Var = qc1Var.f;
        ObjectAnimator objectAnimator = qc1Var.g0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == qc1Var.c0) {
            return false;
        }
        qc1Var.invalidate();
        if (!qc1Var.a0) {
            return true;
        }
        qc1Var.a0 = false;
        if (qc1Var.b0 == i) {
            return true;
        }
        ObjectAnimator objectAnimator2 = qc1Var.g0;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && i == qc1Var.c0) {
            return true;
        }
        ObjectAnimator objectAnimator3 = qc1Var.g0;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        kc1Var.getEditText().setScrollY(qc1Var.b0);
        aw3 editText = kc1Var.getEditText();
        int i2 = qc1Var.b0;
        qc1Var.c0 = i;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
        qc1Var.g0 = ofInt;
        ofInt.setDuration(240L);
        qc1Var.g0.setInterpolator(k63.h);
        qc1Var.g0.addListener(new a91((Object) this, (byte) 2));
        qc1Var.g0.start();
        return false;
    }

    @Override // ow3
    public final void x() {
        this.h0.M.e = true;
    }
}

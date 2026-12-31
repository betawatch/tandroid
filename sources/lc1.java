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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lc1 extends jw3 {
    public rn0 g0;
    public cn0 h0;
    public final /* synthetic */ wue i0;
    public final /* synthetic */ nn0 j0;
    public final /* synthetic */ qc1 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc1(qc1 qc1Var, Context context, cqa cqaVar, int i, j63 j63Var, wue wueVar, nn0 nn0Var) {
        super(context, cqaVar, null, i, true, j63Var);
        this.k0 = qc1Var;
        this.i0 = wueVar;
        this.j0 = nn0Var;
    }

    @Override // jw3
    public final void C() {
        this.k0.P.a();
    }

    @Override // jw3
    public final boolean b() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        qc1 qc1Var = this.k0;
        if ((qc1Var instanceof ad1) && ((ad1) qc1Var).R1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // jw3
    public final void g() {
        super.g();
        w34 emojiView = getEmojiView();
        if (emojiView != null) {
            qc1 qc1Var = this.k0;
            if (qc1Var.getEditTextStyle() == 2 || qc1Var.getEditTextStyle() == 3) {
                emojiView.A0 = false;
                emojiView.z2 = false;
                emojiView.setShouldDrawBackground(false);
                if (qc1Var instanceof uc1) {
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

    @Override // jw3
    public final void h(Canvas canvas, ew3 ew3Var) {
        Bitmap bitmap;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        View view = ew3Var;
        qc1 qc1Var = this.k0;
        ogb ogbVar = qc1Var.d;
        RectF rectF = qc1Var.C0;
        rectF.set(0.0f, 0.0f, view.getWidth(), pm.M(29.0f) + view.getHeight());
        if (qc1Var.k0 != null) {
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
                cn0 c = qc1Var.k0.c(view, null, false);
                c.q(u3h.i(this.i0));
                this.h0 = c;
                c.u(pm.M(29.0f), pm.M(29.0f), i, i2, true);
                cn0 cn0Var = this.h0;
                cn0Var.X = true;
                cn0Var.v(pm.M(32.0f));
                cn0 cn0Var2 = this.h0;
                cn0Var2.V.g = 0.4f;
                cn0Var2.o();
            }
            Rect rect = pm.Q;
            rectF.round(rect);
            this.h0.setBounds(rect);
            this.h0.draw(canvas);
            return;
        }
        if (qc1Var.g()) {
            rn0 rn0Var = this.g0;
            if (rn0Var == null) {
                rn0Var = new rn0(this.j0, view, 7, false);
                this.g0 = rn0Var;
            }
            qc1Var.h(rn0Var, canvas, qc1Var.C0, pm.M(29.0f), false, 0.0f, -view.getY(), false);
            ogbVar.m = pm.M(29.0f);
            ogbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, pm.M(29.0f) + ((int) rectF.bottom));
            ogbVar.draw(canvas);
            return;
        }
        Paint paint = qc1Var.e;
        FrameLayout frameLayout = qc1Var.N;
        if (qc1Var.r0 > 0.0f && qc1Var.x0 != null && qc1Var.v0 != null && (bitmap = qc1Var.u0) != null && !bitmap.isRecycled()) {
            qc1Var.w0.reset();
            qc1Var.w0.postScale(frameLayout.getWidth() / qc1Var.u0.getWidth(), frameLayout.getHeight() / qc1Var.u0.getHeight());
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i3 = 0; i3 < 8 && view != null; i3++) {
                f += view.getX();
                f2 += view.getY();
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            qc1Var.w0.postTranslate(-f, -f2);
            qc1Var.v0.setLocalMatrix(qc1Var.w0);
            qc1Var.x0.setAlpha((int) (qc1Var.r0 * 255.0f * 0.95f));
            canvas.drawRoundRect(rectF, 0.0f, 0.0f, qc1Var.x0);
        }
        paint.setAlpha((int) (qc1Var.x0 == null ? 128.0f : pm.Y1(qc1Var.r0, 128, ws7.i2) * 0.95f));
        canvas.drawRoundRect(rectF, 0.0f, 0.0f, paint);
    }

    @Override // jw3
    public final void r() {
        this.k0.P.a();
    }

    @Override // jw3
    public final void t(int i, int i2) {
        this.k0.s(i, i2);
    }

    @Override // jw3
    public final boolean w(int i) {
        qc1 qc1Var = this.k0;
        lc1 lc1Var = qc1Var.f;
        ObjectAnimator objectAnimator = qc1Var.j0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == qc1Var.f0) {
            return false;
        }
        qc1Var.invalidate();
        if (!qc1Var.d0) {
            return true;
        }
        qc1Var.d0 = false;
        if (qc1Var.e0 == i) {
            return true;
        }
        ObjectAnimator objectAnimator2 = qc1Var.j0;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && i == qc1Var.f0) {
            return true;
        }
        ObjectAnimator objectAnimator3 = qc1Var.j0;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        lc1Var.getEditText().setScrollY(qc1Var.e0);
        xv3 editText = lc1Var.getEditText();
        int i2 = qc1Var.e0;
        qc1Var.f0 = i;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
        qc1Var.j0 = ofInt;
        ofInt.setDuration(240L);
        qc1Var.j0.setInterpolator(t43.h);
        qc1Var.j0.addListener(new hz0(this, (byte) 3));
        qc1Var.j0.start();
        return false;
    }

    @Override // jw3
    public final void x() {
        this.k0.P.e = true;
    }
}

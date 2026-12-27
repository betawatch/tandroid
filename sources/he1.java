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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class he1 extends b14 {
    public to0 g0;
    public eo0 h0;
    public final /* synthetic */ krd i0;
    public final /* synthetic */ po0 j0;
    public final /* synthetic */ ne1 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he1(ne1 ne1Var, Context context, b6b b6bVar, int i, ua3 ua3Var, krd krdVar, po0 po0Var) {
        super(context, b6bVar, null, i, true, ua3Var);
        this.k0 = ne1Var;
        this.i0 = krdVar;
        this.j0 = po0Var;
    }

    @Override // b14
    public final void C() {
        this.k0.P.a();
    }

    @Override // b14
    public final boolean b() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ne1 ne1Var = this.k0;
        if ((ne1Var instanceof xe1) && ((xe1) ne1Var).R1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // b14
    public final void g() {
        super.g();
        j94 emojiView = getEmojiView();
        if (emojiView != null) {
            ne1 ne1Var = this.k0;
            if (ne1Var.getEditTextStyle() == 2 || ne1Var.getEditTextStyle() == 3) {
                emojiView.A0 = false;
                emojiView.z2 = false;
                emojiView.setShouldDrawBackground(false);
                if (ne1Var instanceof re1) {
                    emojiView.setPadding(0, 0, 0, an.n);
                    emojiView.c = 3;
                }
                emojiView.updateColors();
            }
        }
        if (emojiView != null) {
            emojiView.N2 = true;
            emojiView.setClipToOutline(true);
            emojiView.setOutlineProvider(new sk((byte) 1));
        }
    }

    @Override // b14
    public final void h(Canvas canvas, w04 w04Var) {
        Bitmap bitmap;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        View view = w04Var;
        ne1 ne1Var = this.k0;
        lxb lxbVar = ne1Var.d;
        RectF rectF = ne1Var.C0;
        rectF.set(0.0f, 0.0f, view.getWidth(), an.M(29.0f) + view.getHeight());
        if (ne1Var.k0 != null) {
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
                eo0 c = ne1Var.k0.c(view, null, false);
                c.q(r1g.i(this.i0));
                this.h0 = c;
                c.u(an.M(29.0f), an.M(29.0f), i, i2, true);
                eo0 eo0Var = this.h0;
                eo0Var.X = true;
                eo0Var.v(an.M(32.0f));
                eo0 eo0Var2 = this.h0;
                eo0Var2.V.g = 0.4f;
                eo0Var2.o();
            }
            Rect rect = an.Q;
            rectF.round(rect);
            this.h0.setBounds(rect);
            this.h0.draw(canvas);
            return;
        }
        if (ne1Var.g()) {
            to0 to0Var = this.g0;
            if (to0Var == null) {
                to0Var = new to0(this.j0, view, 7, false);
                this.g0 = to0Var;
            }
            ne1Var.h(to0Var, canvas, ne1Var.C0, an.M(29.0f), false, 0.0f, -view.getY(), false);
            lxbVar.m = an.M(29.0f);
            lxbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, an.M(29.0f) + ((int) rectF.bottom));
            lxbVar.draw(canvas);
            return;
        }
        Paint paint = ne1Var.e;
        FrameLayout frameLayout = ne1Var.N;
        if (ne1Var.r0 > 0.0f && ne1Var.x0 != null && ne1Var.v0 != null && (bitmap = ne1Var.u0) != null && !bitmap.isRecycled()) {
            ne1Var.w0.reset();
            ne1Var.w0.postScale(frameLayout.getWidth() / ne1Var.u0.getWidth(), frameLayout.getHeight() / ne1Var.u0.getHeight());
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i3 = 0; i3 < 8 && view != null; i3++) {
                f += view.getX();
                f2 += view.getY();
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            ne1Var.w0.postTranslate(-f, -f2);
            ne1Var.v0.setLocalMatrix(ne1Var.w0);
            ne1Var.x0.setAlpha((int) (ne1Var.r0 * 255.0f * 0.95f));
            canvas.drawRoundRect(rectF, 0.0f, 0.0f, ne1Var.x0);
        }
        paint.setAlpha((int) (ne1Var.x0 == null ? 128.0f : an.Y1(ne1Var.r0, 128, e38.i2) * 0.95f));
        canvas.drawRoundRect(rectF, 0.0f, 0.0f, paint);
    }

    @Override // b14
    public final void r() {
        this.k0.P.a();
    }

    @Override // b14
    public final void t(int i, int i2) {
        this.k0.s(i, i2);
    }

    @Override // b14
    public final boolean w(int i) {
        ne1 ne1Var = this.k0;
        he1 he1Var = ne1Var.f;
        ObjectAnimator objectAnimator = ne1Var.j0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == ne1Var.f0) {
            return false;
        }
        ne1Var.invalidate();
        if (!ne1Var.d0) {
            return true;
        }
        ne1Var.d0 = false;
        if (ne1Var.e0 == i) {
            return true;
        }
        ObjectAnimator objectAnimator2 = ne1Var.j0;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && i == ne1Var.f0) {
            return true;
        }
        ObjectAnimator objectAnimator3 = ne1Var.j0;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        he1Var.getEditText().setScrollY(ne1Var.e0);
        o04 editText = he1Var.getEditText();
        int i2 = ne1Var.e0;
        ne1Var.f0 = i;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
        ne1Var.j0 = ofInt;
        ofInt.setDuration(240L);
        ne1Var.j0.setInterpolator(d93.h);
        ne1Var.j0.addListener(new k01(this, (byte) 4));
        ne1Var.j0.start();
        return false;
    }

    @Override // b14
    public final void x() {
        this.k0.P.e = true;
    }
}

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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class le1 extends e14 {
    public wo0 g0;
    public ho0 h0;
    public final /* synthetic */ z6c i0;
    public final /* synthetic */ so0 j0;
    public final /* synthetic */ re1 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public le1(re1 re1Var, Context context, j5b j5bVar, int i, ab3 ab3Var, z6c z6cVar, so0 so0Var) {
        super(context, j5bVar, null, i, true, ab3Var);
        this.k0 = re1Var;
        this.i0 = z6cVar;
        this.j0 = so0Var;
    }

    @Override // e14
    public final void C() {
        this.k0.P.a();
    }

    @Override // e14
    public final boolean b() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        re1 re1Var = this.k0;
        if ((re1Var instanceof bf1) && ((bf1) re1Var).R1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // e14
    public final void g() {
        super.g();
        n94 emojiView = getEmojiView();
        if (emojiView != null) {
            re1 re1Var = this.k0;
            if (re1Var.getEditTextStyle() == 2 || re1Var.getEditTextStyle() == 3) {
                emojiView.A0 = false;
                emojiView.z2 = false;
                emojiView.setShouldDrawBackground(false);
                if (re1Var instanceof ve1) {
                    emojiView.setPadding(0, 0, 0, cn.n);
                    emojiView.c = 3;
                }
                emojiView.updateColors();
            }
        }
        if (emojiView != null) {
            emojiView.N2 = true;
            emojiView.setClipToOutline(true);
            emojiView.setOutlineProvider(new tk((byte) 1));
        }
    }

    @Override // e14
    public final void h(Canvas canvas, z04 z04Var) {
        Bitmap bitmap;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        View view = z04Var;
        re1 re1Var = this.k0;
        uwb uwbVar = re1Var.d;
        RectF rectF = re1Var.C0;
        rectF.set(0.0f, 0.0f, view.getWidth(), cn.M(29.0f) + view.getHeight());
        if (re1Var.k0 != null) {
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
                ho0 c = re1Var.k0.c(view, null, false);
                c.q(che.i(this.i0));
                this.h0 = c;
                c.u(cn.M(29.0f), cn.M(29.0f), i, i2, true);
                ho0 ho0Var = this.h0;
                ho0Var.X = true;
                ho0Var.v(cn.M(32.0f));
                ho0 ho0Var2 = this.h0;
                ho0Var2.V.g = 0.4f;
                ho0Var2.o();
            }
            Rect rect = cn.Q;
            rectF.round(rect);
            this.h0.setBounds(rect);
            this.h0.draw(canvas);
            return;
        }
        if (re1Var.g()) {
            wo0 wo0Var = this.g0;
            if (wo0Var == null) {
                wo0Var = new wo0(this.j0, view, 7, false);
                this.g0 = wo0Var;
            }
            re1Var.h(wo0Var, canvas, re1Var.C0, cn.M(29.0f), false, 0.0f, -view.getY(), false);
            uwbVar.m = cn.M(29.0f);
            uwbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, cn.M(29.0f) + ((int) rectF.bottom));
            uwbVar.draw(canvas);
            return;
        }
        Paint paint = re1Var.e;
        FrameLayout frameLayout = re1Var.N;
        if (re1Var.r0 > 0.0f && re1Var.x0 != null && re1Var.v0 != null && (bitmap = re1Var.u0) != null && !bitmap.isRecycled()) {
            re1Var.w0.reset();
            re1Var.w0.postScale(frameLayout.getWidth() / re1Var.u0.getWidth(), frameLayout.getHeight() / re1Var.u0.getHeight());
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i3 = 0; i3 < 8 && view != null; i3++) {
                f += view.getX();
                f2 += view.getY();
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            re1Var.w0.postTranslate(-f, -f2);
            re1Var.v0.setLocalMatrix(re1Var.w0);
            re1Var.x0.setAlpha((int) (re1Var.r0 * 255.0f * 0.95f));
            canvas.drawRoundRect(rectF, 0.0f, 0.0f, re1Var.x0);
        }
        paint.setAlpha((int) (re1Var.x0 == null ? 128.0f : cn.Y1(re1Var.r0, 128, v28.i2) * 0.95f));
        canvas.drawRoundRect(rectF, 0.0f, 0.0f, paint);
    }

    @Override // e14
    public final void r() {
        this.k0.P.a();
    }

    @Override // e14
    public final void t(int i, int i2) {
        this.k0.s(i, i2);
    }

    @Override // e14
    public final boolean w(int i) {
        re1 re1Var = this.k0;
        le1 le1Var = re1Var.f;
        ObjectAnimator objectAnimator = re1Var.j0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == re1Var.f0) {
            return false;
        }
        re1Var.invalidate();
        if (!re1Var.d0) {
            return true;
        }
        re1Var.d0 = false;
        if (re1Var.e0 == i) {
            return true;
        }
        ObjectAnimator objectAnimator2 = re1Var.j0;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && i == re1Var.f0) {
            return true;
        }
        ObjectAnimator objectAnimator3 = re1Var.j0;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        le1Var.getEditText().setScrollY(re1Var.e0);
        r04 editText = le1Var.getEditText();
        int i2 = re1Var.e0;
        re1Var.f0 = i;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
        re1Var.j0 = ofInt;
        ofInt.setDuration(240L);
        re1Var.j0.setInterpolator(k93.h);
        re1Var.j0.addListener(new p01(this, (byte) 4));
        re1Var.j0.start();
        return false;
    }

    @Override // e14
    public final void x() {
        this.k0.P.e = true;
    }
}

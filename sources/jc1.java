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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class jc1 extends nw3 {
    public um0 d0;
    public gm0 e0;
    public final /* synthetic */ stb f0;
    public final /* synthetic */ qm0 g0;
    public final /* synthetic */ pc1 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jc1(pc1 pc1Var, Context context, psa psaVar, int i, w73 w73Var, stb stbVar, qm0 qm0Var) {
        super(context, psaVar, null, i, true, w73Var);
        this.h0 = pc1Var;
        this.f0 = stbVar;
        this.g0 = qm0Var;
    }

    @Override // nw3
    public final void C() {
        this.h0.M.a();
    }

    @Override // nw3
    public final boolean b() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        pc1 pc1Var = this.h0;
        if ((pc1Var instanceof yc1) && ((yc1) pc1Var).O1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // nw3
    public final void g() {
        super.g();
        r44 emojiView = getEmojiView();
        if (emojiView != null) {
            pc1 pc1Var = this.h0;
            if (pc1Var.getEditTextStyle() == 2 || pc1Var.getEditTextStyle() == 3) {
                emojiView.x0 = false;
                emojiView.x2 = false;
                emojiView.setShouldDrawBackground(false);
                if (pc1Var instanceof tc1) {
                    emojiView.setPadding(0, 0, 0, ol.n);
                    emojiView.c = 3;
                }
                emojiView.updateColors();
            }
        }
        if (emojiView != null) {
            emojiView.L2 = true;
            emojiView.setClipToOutline(true);
            emojiView.setOutlineProvider(new fj((byte) 1));
        }
    }

    @Override // nw3
    public final void h(Canvas canvas, hw3 hw3Var) {
        Bitmap bitmap;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        View view = hw3Var;
        pc1 pc1Var = this.h0;
        pjb pjbVar = pc1Var.d;
        RectF rectF = pc1Var.z0;
        rectF.set(0.0f, 0.0f, view.getWidth(), ol.M(29.0f) + view.getHeight());
        if (pc1Var.h0 != null) {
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
                gm0 c = pc1Var.h0.c(view, null, false);
                c.q(i0e.i(this.f0));
                this.e0 = c;
                c.u(ol.M(29.0f), ol.M(29.0f), i, i2, true);
                gm0 gm0Var = this.e0;
                gm0Var.U = true;
                gm0Var.v(ol.M(32.0f));
                gm0 gm0Var2 = this.e0;
                gm0Var2.S.g = 0.4f;
                gm0Var2.o();
            }
            Rect rect = ol.Q;
            rectF.round(rect);
            this.e0.setBounds(rect);
            this.e0.draw(canvas);
            return;
        }
        if (pc1Var.g()) {
            um0 um0Var = this.d0;
            if (um0Var == null) {
                um0Var = new um0(this.g0, view, 7, false);
                this.d0 = um0Var;
            }
            pc1Var.h(um0Var, canvas, pc1Var.z0, ol.M(29.0f), false, 0.0f, -view.getY(), false);
            pjbVar.m = ol.M(29.0f);
            pjbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, ol.M(29.0f) + ((int) rectF.bottom));
            pjbVar.draw(canvas);
            return;
        }
        Paint paint = pc1Var.e;
        FrameLayout frameLayout = pc1Var.K;
        if (pc1Var.o0 > 0.0f && pc1Var.u0 != null && pc1Var.s0 != null && (bitmap = pc1Var.r0) != null && !bitmap.isRecycled()) {
            pc1Var.t0.reset();
            pc1Var.t0.postScale(frameLayout.getWidth() / pc1Var.r0.getWidth(), frameLayout.getHeight() / pc1Var.r0.getHeight());
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i3 = 0; i3 < 8 && view != null; i3++) {
                f += view.getX();
                f2 += view.getY();
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            pc1Var.t0.postTranslate(-f, -f2);
            pc1Var.s0.setLocalMatrix(pc1Var.t0);
            pc1Var.u0.setAlpha((int) (pc1Var.o0 * 255.0f * 0.95f));
            canvas.drawRoundRect(rectF, 0.0f, 0.0f, pc1Var.u0);
        }
        paint.setAlpha((int) (pc1Var.u0 == null ? 128.0f : ol.V1(pc1Var.o0, 128, es7.i2) * 0.95f));
        canvas.drawRoundRect(rectF, 0.0f, 0.0f, paint);
    }

    @Override // nw3
    public final void r() {
        this.h0.M.a();
    }

    @Override // nw3
    public final void t(int i, int i2) {
        this.h0.s(i, i2);
    }

    @Override // nw3
    public final boolean w(int i) {
        pc1 pc1Var = this.h0;
        jc1 jc1Var = pc1Var.f;
        ObjectAnimator objectAnimator = pc1Var.g0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == pc1Var.c0) {
            return false;
        }
        pc1Var.invalidate();
        if (!pc1Var.a0) {
            return true;
        }
        pc1Var.a0 = false;
        if (pc1Var.b0 == i) {
            return true;
        }
        ObjectAnimator objectAnimator2 = pc1Var.g0;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && i == pc1Var.c0) {
            return true;
        }
        ObjectAnimator objectAnimator3 = pc1Var.g0;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        jc1Var.getEditText().setScrollY(pc1Var.b0);
        zv3 editText = jc1Var.getEditText();
        int i2 = pc1Var.b0;
        pc1Var.c0 = i;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
        pc1Var.g0 = ofInt;
        ofInt.setDuration(240L);
        pc1Var.g0.setInterpolator(j63.h);
        pc1Var.g0.addListener(new z81((Object) this, (byte) 2));
        pc1Var.g0.start();
        return false;
    }

    @Override // nw3
    public final void x() {
        this.h0.M.e = true;
    }
}

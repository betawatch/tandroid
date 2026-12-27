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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ge1 extends a14 {
    public to0 g0;
    public eo0 h0;
    public final /* synthetic */ bqd i0;
    public final /* synthetic */ po0 j0;
    public final /* synthetic */ me1 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge1(me1 me1Var, Context context, c5b c5bVar, int i, ta3 ta3Var, bqd bqdVar, po0 po0Var) {
        super(context, c5bVar, null, i, true, ta3Var);
        this.k0 = me1Var;
        this.i0 = bqdVar;
        this.j0 = po0Var;
    }

    @Override // a14
    public final void C() {
        this.k0.P.a();
    }

    @Override // a14
    public final boolean b() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        me1 me1Var = this.k0;
        if ((me1Var instanceof we1) && ((we1) me1Var).R1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // a14
    public final void g() {
        super.g();
        i94 emojiView = getEmojiView();
        if (emojiView != null) {
            me1 me1Var = this.k0;
            if (me1Var.getEditTextStyle() == 2 || me1Var.getEditTextStyle() == 3) {
                emojiView.A0 = false;
                emojiView.z2 = false;
                emojiView.setShouldDrawBackground(false);
                if (me1Var instanceof qe1) {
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

    @Override // a14
    public final void h(Canvas canvas, v04 v04Var) {
        Bitmap bitmap;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        View view = v04Var;
        me1 me1Var = this.k0;
        nwb nwbVar = me1Var.d;
        RectF rectF = me1Var.C0;
        rectF.set(0.0f, 0.0f, view.getWidth(), an.M(29.0f) + view.getHeight());
        if (me1Var.k0 != null) {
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
                eo0 c = me1Var.k0.c(view, null, false);
                c.q(d0g.i(this.i0));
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
        if (me1Var.g()) {
            to0 to0Var = this.g0;
            if (to0Var == null) {
                to0Var = new to0(this.j0, view, 7, false);
                this.g0 = to0Var;
            }
            me1Var.h(to0Var, canvas, me1Var.C0, an.M(29.0f), false, 0.0f, -view.getY(), false);
            nwbVar.m = an.M(29.0f);
            nwbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, an.M(29.0f) + ((int) rectF.bottom));
            nwbVar.draw(canvas);
            return;
        }
        Paint paint = me1Var.e;
        FrameLayout frameLayout = me1Var.N;
        if (me1Var.r0 > 0.0f && me1Var.x0 != null && me1Var.v0 != null && (bitmap = me1Var.u0) != null && !bitmap.isRecycled()) {
            me1Var.w0.reset();
            me1Var.w0.postScale(frameLayout.getWidth() / me1Var.u0.getWidth(), frameLayout.getHeight() / me1Var.u0.getHeight());
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i3 = 0; i3 < 8 && view != null; i3++) {
                f += view.getX();
                f2 += view.getY();
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            me1Var.w0.postTranslate(-f, -f2);
            me1Var.v0.setLocalMatrix(me1Var.w0);
            me1Var.x0.setAlpha((int) (me1Var.r0 * 255.0f * 0.95f));
            canvas.drawRoundRect(rectF, 0.0f, 0.0f, me1Var.x0);
        }
        paint.setAlpha((int) (me1Var.x0 == null ? 128.0f : an.Y1(me1Var.r0, 128, q28.i2) * 0.95f));
        canvas.drawRoundRect(rectF, 0.0f, 0.0f, paint);
    }

    @Override // a14
    public final void r() {
        this.k0.P.a();
    }

    @Override // a14
    public final void t(int i, int i2) {
        this.k0.s(i, i2);
    }

    @Override // a14
    public final boolean w(int i) {
        me1 me1Var = this.k0;
        ge1 ge1Var = me1Var.f;
        ObjectAnimator objectAnimator = me1Var.j0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == me1Var.f0) {
            return false;
        }
        me1Var.invalidate();
        if (!me1Var.d0) {
            return true;
        }
        me1Var.d0 = false;
        if (me1Var.e0 == i) {
            return true;
        }
        ObjectAnimator objectAnimator2 = me1Var.j0;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && i == me1Var.f0) {
            return true;
        }
        ObjectAnimator objectAnimator3 = me1Var.j0;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        ge1Var.getEditText().setScrollY(me1Var.e0);
        n04 editText = ge1Var.getEditText();
        int i2 = me1Var.e0;
        me1Var.f0 = i;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
        me1Var.j0 = ofInt;
        ofInt.setDuration(240L);
        me1Var.j0.setInterpolator(c93.h);
        me1Var.j0.addListener(new k01(this, (byte) 4));
        me1Var.j0.start();
        return false;
    }

    @Override // a14
    public final void x() {
        this.k0.P.e = true;
    }
}

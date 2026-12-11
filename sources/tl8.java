// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tl8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final fy c;
    public final lf0 d;
    private Path e;
    public final /* synthetic */ ul8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tl8(ul8 ul8Var, Context context) {
        super(context);
        this.f = ul8Var;
        this.e = new Path();
        new Paint(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        frameLayout.setOutlineProvider(new rj((byte) 10));
        frameLayout.setClipToOutline(true);
        lf0 lf0Var = new lf0(context);
        this.d = lf0Var;
        frameLayout.addView(lf0Var);
        frameLayout.setWillNotDraw(false);
        fy fyVar = new fy(context);
        this.c = fyVar;
        fyVar.setBackgroundColor(0);
        frameLayout.addView(fyVar, b1f.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        fyVar.addView(textureView, b1f.c(-1.0f, -1));
        addView(frameLayout, b1f.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        Path path;
        Path path2;
        Path path3;
        ul8 ul8Var = this.f;
        float[] fArr = ul8Var.m;
        qxa qxaVar = ul8Var.j;
        if (!ul8Var.n || ul8Var.e == null || ul8Var.a == null) {
            return;
        }
        ul8Var.i();
        float left = ul8Var.o - getLeft();
        float top = ul8Var.p - getTop();
        canvas.save();
        float f2 = ul8Var.O;
        float f3 = ul8Var.A;
        float f4 = ((f2 * f3) + 1.0f) - f3;
        canvas.scale(f4, f4, ul8Var.s + left, ul8Var.t + top);
        float f5 = ul8Var.J;
        float f6 = ul8Var.A;
        canvas.translate((f5 * f6) + left, (ul8Var.K * f6) + top);
        ImageReceiver imageReceiver = ul8Var.g;
        if (imageReceiver != null && imageReceiver.E()) {
            float f7 = ul8Var.B;
            if (f7 != 1.0f) {
                float f8 = f7 + 0.10666667f;
                ul8Var.B = f8;
                if (f8 > 1.0f) {
                    ul8Var.B = 1.0f;
                } else {
                    ul8Var.f();
                }
            }
            ul8Var.g.setAlpha(ul8Var.B);
        }
        float f9 = ul8Var.u;
        float f10 = ul8Var.v;
        float f11 = ul8Var.w;
        float f12 = ul8Var.y;
        if (f11 == f12 && ul8Var.x == ul8Var.z) {
            f = 1.0f;
        } else {
            float f13 = f4 < 1.0f ? 0.0f : f4 < 1.4f ? (f4 - 1.0f) / 0.4f : 1.0f;
            float f14 = ul8Var.z;
            f = 1.0f;
            float f15 = ul8Var.x;
            float f16 = ((f14 - f15) / 2.0f) * f13;
            f9 -= f16;
            float f17 = ((f12 - f11) / 2.0f) * f13;
            f10 -= f17;
            ImageReceiver imageReceiver2 = ul8Var.f;
            if (imageReceiver2 != null) {
                imageReceiver2.i0(f9, f10, (f16 * 2.0f) + f15, (f17 * 2.0f) + f11);
            }
        }
        if (ul8Var.R) {
            float f18 = ul8Var.s - ul8Var.u;
            FrameLayout frameLayout = this.a;
            frameLayout.setPivotX(f18);
            frameLayout.setPivotY(ul8Var.t - ul8Var.v);
            frameLayout.setScaleY(f4);
            frameLayout.setScaleX(f4);
            frameLayout.setTranslationX((ul8Var.J * f4 * ul8Var.A) + f9 + left);
            frameLayout.setTranslationY((ul8Var.K * f4 * ul8Var.A) + f10 + top);
        } else {
            ImageReceiver imageReceiver3 = ul8Var.f;
            if (imageReceiver3 != null) {
                if (ul8Var.B != f) {
                    if (imageReceiver3.y() != null || ul8Var.f.m() != null || ul8Var.g.y() != null || ul8Var.g.m() != null) {
                        invalidate();
                    }
                    ul8Var.f.h(canvas, null);
                    ImageReceiver imageReceiver4 = ul8Var.g;
                    ImageReceiver imageReceiver5 = ul8Var.f;
                    imageReceiver4.i0(imageReceiver5.L0, imageReceiver5.M0, imageReceiver5.N0, imageReceiver5.O0);
                    ul8Var.g.h(canvas, null);
                } else {
                    ul8Var.g.i0(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.N0, imageReceiver3.O0);
                    ul8Var.g.h(canvas, null);
                    if (ul8Var.g.y() != null || ul8Var.g.m() != null) {
                        invalidate();
                    }
                }
            }
        }
        if (ul8Var.i) {
            ul8Var.h.setAlpha(ul8Var.f.getAlpha());
            ul8Var.h.s0(ul8Var.f.z());
            ImageReceiver imageReceiver6 = ul8Var.h;
            ImageReceiver imageReceiver7 = ul8Var.f;
            imageReceiver6.i0(imageReceiver7.L0, imageReceiver7.M0, imageReceiver7.N0, imageReceiver7.O0);
            ul8Var.h.h(canvas, null);
            int[] z = ul8Var.f.z();
            float f19 = z[0];
            fArr[1] = f19;
            fArr[0] = f19;
            float f20 = z[1];
            fArr[3] = f20;
            fArr[2] = f20;
            float f21 = z[2];
            fArr[5] = f21;
            fArr[4] = f21;
            float f22 = z[3];
            fArr[7] = f22;
            fArr[6] = f22;
            RectF rectF = am.P;
            ImageReceiver imageReceiver8 = ul8Var.f;
            rectF.set(imageReceiver8.L0, imageReceiver8.M0, imageReceiver8.w(), ul8Var.f.x());
            path = ul8Var.l;
            path.rewind();
            path2 = ul8Var.l;
            path2.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.save();
            path3 = ul8Var.l;
            canvas.clipPath(path3);
            if (ul8Var.k != null) {
                ImageReceiver imageReceiver9 = ul8Var.f;
                canvas.translate(imageReceiver9.L0, imageReceiver9.M0);
                pxa pxaVar = ul8Var.k;
                tl8 tl8Var = ul8Var.d;
                ImageReceiver imageReceiver10 = ul8Var.f;
                pxaVar.c(canvas, tl8Var, (int) imageReceiver10.N0, (int) imageReceiver10.O0, 1.0f, false);
            } else {
                qxaVar.h(vo2.o(-1, (int) (ul8Var.f.getAlpha() * 82.875f)));
                ImageReceiver imageReceiver11 = ul8Var.f;
                qxaVar.setBounds((int) imageReceiver11.L0, (int) imageReceiver11.M0, (int) imageReceiver11.w(), (int) ul8Var.f.x());
                qxaVar.draw(canvas);
            }
            canvas.restore();
            invalidate();
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        sl8 sl8Var;
        ul8 ul8Var = this.f;
        float[] fArr = ul8Var.Q;
        if (ul8Var.C == null) {
            float f3 = ul8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                ul8Var.P = f4;
                if (f4 > 1.0f) {
                    ul8Var.P = 1.0f;
                } else {
                    ul8Var.f();
                }
            }
        }
        float interpolation = r63.f.getInterpolation(ul8Var.P) * ul8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation == 1.0f || (sl8Var = ul8Var.F) == null) {
            a(canvas);
            super.dispatchDraw(canvas);
            f = 0.0f;
            f2 = measuredHeight;
        } else {
            sl8Var.b(fArr);
            canvas.save();
            float f5 = 1.0f - interpolation;
            float f6 = fArr[0] * f5;
            float measuredHeight2 = (fArr[1] * f5) + (getMeasuredHeight() * interpolation);
            canvas.clipRect(0.0f, f6, getMeasuredWidth(), measuredHeight2);
            a(canvas);
            super.dispatchDraw(canvas);
            canvas.restore();
            f2 = measuredHeight2;
            f = f6;
        }
        ul8Var.d(canvas, 1.0f - interpolation, ul8Var.o - getLeft(), ul8Var.p - getTop(), f, f2);
    }
}

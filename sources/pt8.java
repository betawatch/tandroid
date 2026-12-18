// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pt8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final iy c;
    public final xf0 d;
    private Path e;
    public final /* synthetic */ qt8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt8(qt8 qt8Var, Context context) {
        super(context);
        this.f = qt8Var;
        this.e = new Path();
        new Paint(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        frameLayout.setOutlineProvider(new tj((byte) 8));
        frameLayout.setClipToOutline(true);
        xf0 xf0Var = new xf0(context);
        this.d = xf0Var;
        frameLayout.addView(xf0Var);
        frameLayout.setWillNotDraw(false);
        iy iyVar = new iy(context);
        this.c = iyVar;
        iyVar.setBackgroundColor(0);
        frameLayout.addView(iyVar, zdf.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        iyVar.addView(textureView, zdf.c(-1.0f, -1));
        addView(frameLayout, zdf.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        Path path;
        Path path2;
        Path path3;
        qt8 qt8Var = this.f;
        float[] fArr = qt8Var.m;
        b7b b7bVar = qt8Var.j;
        if (!qt8Var.n || qt8Var.e == null || qt8Var.a == null) {
            return;
        }
        qt8Var.i();
        float left = qt8Var.o - getLeft();
        float top = qt8Var.p - getTop();
        canvas.save();
        float f2 = qt8Var.O;
        float f3 = qt8Var.A;
        float f4 = ((f2 * f3) + 1.0f) - f3;
        canvas.scale(f4, f4, qt8Var.s + left, qt8Var.t + top);
        float f5 = qt8Var.J;
        float f6 = qt8Var.A;
        canvas.translate((f5 * f6) + left, (qt8Var.K * f6) + top);
        ImageReceiver imageReceiver = qt8Var.g;
        if (imageReceiver != null && imageReceiver.D()) {
            float f7 = qt8Var.B;
            if (f7 != 1.0f) {
                float f8 = f7 + 0.10666667f;
                qt8Var.B = f8;
                if (f8 > 1.0f) {
                    qt8Var.B = 1.0f;
                } else {
                    qt8Var.f();
                }
            }
            qt8Var.g.setAlpha(qt8Var.B);
        }
        float f9 = qt8Var.u;
        float f10 = qt8Var.v;
        float f11 = qt8Var.w;
        float f12 = qt8Var.y;
        if (f11 == f12 && qt8Var.x == qt8Var.z) {
            f = 1.0f;
        } else {
            float f13 = f4 < 1.0f ? 0.0f : f4 < 1.4f ? (f4 - 1.0f) / 0.4f : 1.0f;
            float f14 = qt8Var.z;
            f = 1.0f;
            float f15 = qt8Var.x;
            float f16 = ((f14 - f15) / 2.0f) * f13;
            f9 -= f16;
            float f17 = ((f12 - f11) / 2.0f) * f13;
            f10 -= f17;
            ImageReceiver imageReceiver2 = qt8Var.f;
            if (imageReceiver2 != null) {
                imageReceiver2.h0(f9, f10, (f16 * 2.0f) + f15, (f17 * 2.0f) + f11);
            }
        }
        if (qt8Var.R) {
            float f18 = qt8Var.s - qt8Var.u;
            FrameLayout frameLayout = this.a;
            frameLayout.setPivotX(f18);
            frameLayout.setPivotY(qt8Var.t - qt8Var.v);
            frameLayout.setScaleY(f4);
            frameLayout.setScaleX(f4);
            frameLayout.setTranslationX((qt8Var.J * f4 * qt8Var.A) + f9 + left);
            frameLayout.setTranslationY((qt8Var.K * f4 * qt8Var.A) + f10 + top);
        } else {
            ImageReceiver imageReceiver3 = qt8Var.f;
            if (imageReceiver3 != null) {
                if (qt8Var.B != f) {
                    if (imageReceiver3.x() != null || qt8Var.f.l() != null || qt8Var.g.x() != null || qt8Var.g.l() != null) {
                        invalidate();
                    }
                    qt8Var.f.g(canvas);
                    ImageReceiver imageReceiver4 = qt8Var.g;
                    ImageReceiver imageReceiver5 = qt8Var.f;
                    imageReceiver4.h0(imageReceiver5.O0, imageReceiver5.P0, imageReceiver5.Q0, imageReceiver5.R0);
                    qt8Var.g.g(canvas);
                } else {
                    qt8Var.g.h0(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.Q0, imageReceiver3.R0);
                    qt8Var.g.g(canvas);
                    if (qt8Var.g.x() != null || qt8Var.g.l() != null) {
                        invalidate();
                    }
                }
            }
        }
        if (qt8Var.i) {
            qt8Var.h.setAlpha(qt8Var.f.getAlpha());
            qt8Var.h.r0(qt8Var.f.y());
            ImageReceiver imageReceiver6 = qt8Var.h;
            ImageReceiver imageReceiver7 = qt8Var.f;
            imageReceiver6.h0(imageReceiver7.O0, imageReceiver7.P0, imageReceiver7.Q0, imageReceiver7.R0);
            qt8Var.h.g(canvas);
            int[] y = qt8Var.f.y();
            float f19 = y[0];
            fArr[1] = f19;
            fArr[0] = f19;
            float f20 = y[1];
            fArr[3] = f20;
            fArr[2] = f20;
            float f21 = y[2];
            fArr[5] = f21;
            fArr[4] = f21;
            float f22 = y[3];
            fArr[7] = f22;
            fArr[6] = f22;
            RectF rectF = cm.P;
            ImageReceiver imageReceiver8 = qt8Var.f;
            rectF.set(imageReceiver8.O0, imageReceiver8.P0, imageReceiver8.v(), qt8Var.f.w());
            path = qt8Var.l;
            path.rewind();
            path2 = qt8Var.l;
            path2.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.save();
            path3 = qt8Var.l;
            canvas.clipPath(path3);
            if (qt8Var.k != null) {
                ImageReceiver imageReceiver9 = qt8Var.f;
                canvas.translate(imageReceiver9.O0, imageReceiver9.P0);
                a7b a7bVar = qt8Var.k;
                pt8 pt8Var = qt8Var.d;
                ImageReceiver imageReceiver10 = qt8Var.f;
                a7bVar.c(canvas, pt8Var, (int) imageReceiver10.Q0, (int) imageReceiver10.R0, 1.0f, false);
            } else {
                b7bVar.h(lq2.o(-1, (int) (qt8Var.f.getAlpha() * 82.875f)));
                ImageReceiver imageReceiver11 = qt8Var.f;
                b7bVar.setBounds((int) imageReceiver11.O0, (int) imageReceiver11.P0, (int) imageReceiver11.v(), (int) qt8Var.f.w());
                b7bVar.draw(canvas);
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
        ot8 ot8Var;
        qt8 qt8Var = this.f;
        float[] fArr = qt8Var.Q;
        if (qt8Var.C == null) {
            float f3 = qt8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                qt8Var.P = f4;
                if (f4 > 1.0f) {
                    qt8Var.P = 1.0f;
                } else {
                    qt8Var.f();
                }
            }
        }
        float interpolation = i83.f.getInterpolation(qt8Var.P) * qt8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation == 1.0f || (ot8Var = qt8Var.F) == null) {
            a(canvas);
            super.dispatchDraw(canvas);
            f = 0.0f;
            f2 = measuredHeight;
        } else {
            ot8Var.b(fArr);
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
        qt8Var.d(canvas, 1.0f - interpolation, qt8Var.o - getLeft(), qt8Var.p - getTop(), f, f2);
    }
}

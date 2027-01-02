// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rg8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final my c;
    public final vf0 d;
    private Path e;
    public final /* synthetic */ sg8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rg8(sg8 sg8Var, Context context) {
        super(context);
        this.f = sg8Var;
        this.e = new Path();
        new Paint(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        frameLayout.setOutlineProvider(new jk((byte) 9));
        frameLayout.setClipToOutline(true);
        vf0 vf0Var = new vf0(context);
        this.d = vf0Var;
        frameLayout.addView(vf0Var);
        frameLayout.setWillNotDraw(false);
        my myVar = new my(context);
        this.c = myVar;
        myVar.setBackgroundColor(0);
        frameLayout.addView(myVar, f2i.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        myVar.addView(textureView, f2i.c(-1.0f, -1));
        addView(frameLayout, f2i.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        Path path;
        Path path2;
        Path path3;
        sg8 sg8Var = this.f;
        float[] fArr = sg8Var.m;
        wna wnaVar = sg8Var.j;
        if (!sg8Var.n || sg8Var.e == null || sg8Var.a == null) {
            return;
        }
        sg8Var.i();
        float left = sg8Var.o - getLeft();
        float top = sg8Var.p - getTop();
        canvas.save();
        float f2 = sg8Var.O;
        float f3 = sg8Var.A;
        float f4 = ((f2 * f3) + 1.0f) - f3;
        canvas.scale(f4, f4, sg8Var.s + left, sg8Var.t + top);
        float f5 = sg8Var.J;
        float f6 = sg8Var.A;
        canvas.translate((f5 * f6) + left, (sg8Var.K * f6) + top);
        ImageReceiver imageReceiver = sg8Var.g;
        if (imageReceiver != null && imageReceiver.D()) {
            float f7 = sg8Var.B;
            if (f7 != 1.0f) {
                float f8 = f7 + 0.10666667f;
                sg8Var.B = f8;
                if (f8 > 1.0f) {
                    sg8Var.B = 1.0f;
                } else {
                    sg8Var.f();
                }
            }
            sg8Var.g.setAlpha(sg8Var.B);
        }
        float f9 = sg8Var.u;
        float f10 = sg8Var.v;
        float f11 = sg8Var.w;
        float f12 = sg8Var.y;
        if (f11 == f12 && sg8Var.x == sg8Var.z) {
            f = 1.0f;
        } else {
            float f13 = f4 < 1.0f ? 0.0f : f4 < 1.4f ? (f4 - 1.0f) / 0.4f : 1.0f;
            float f14 = sg8Var.z;
            f = 1.0f;
            float f15 = sg8Var.x;
            float f16 = ((f14 - f15) / 2.0f) * f13;
            f9 -= f16;
            float f17 = ((f12 - f11) / 2.0f) * f13;
            f10 -= f17;
            ImageReceiver imageReceiver2 = sg8Var.f;
            if (imageReceiver2 != null) {
                imageReceiver2.g0(f9, f10, (f16 * 2.0f) + f15, (f17 * 2.0f) + f11);
            }
        }
        if (sg8Var.R) {
            float f18 = sg8Var.s - sg8Var.u;
            FrameLayout frameLayout = this.a;
            frameLayout.setPivotX(f18);
            frameLayout.setPivotY(sg8Var.t - sg8Var.v);
            frameLayout.setScaleY(f4);
            frameLayout.setScaleX(f4);
            frameLayout.setTranslationX((sg8Var.J * f4 * sg8Var.A) + f9 + left);
            frameLayout.setTranslationY((sg8Var.K * f4 * sg8Var.A) + f10 + top);
        } else {
            ImageReceiver imageReceiver3 = sg8Var.f;
            if (imageReceiver3 != null) {
                if (sg8Var.B != f) {
                    if (imageReceiver3.x() != null || sg8Var.f.l() != null || sg8Var.g.x() != null || sg8Var.g.l() != null) {
                        invalidate();
                    }
                    sg8Var.f.g(canvas);
                    ImageReceiver imageReceiver4 = sg8Var.g;
                    ImageReceiver imageReceiver5 = sg8Var.f;
                    imageReceiver4.g0(imageReceiver5.O0, imageReceiver5.P0, imageReceiver5.Q0, imageReceiver5.R0);
                    sg8Var.g.g(canvas);
                } else {
                    sg8Var.g.g0(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.Q0, imageReceiver3.R0);
                    sg8Var.g.g(canvas);
                    if (sg8Var.g.x() != null || sg8Var.g.l() != null) {
                        invalidate();
                    }
                }
            }
        }
        if (sg8Var.i) {
            sg8Var.h.setAlpha(sg8Var.f.getAlpha());
            sg8Var.h.q0(sg8Var.f.y());
            ImageReceiver imageReceiver6 = sg8Var.h;
            ImageReceiver imageReceiver7 = sg8Var.f;
            imageReceiver6.g0(imageReceiver7.O0, imageReceiver7.P0, imageReceiver7.Q0, imageReceiver7.R0);
            sg8Var.h.g(canvas);
            int[] y = sg8Var.f.y();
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
            RectF rectF = pm.P;
            ImageReceiver imageReceiver8 = sg8Var.f;
            rectF.set(imageReceiver8.O0, imageReceiver8.P0, imageReceiver8.v(), sg8Var.f.w());
            path = sg8Var.l;
            path.rewind();
            path2 = sg8Var.l;
            path2.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.save();
            path3 = sg8Var.l;
            canvas.clipPath(path3);
            if (sg8Var.k != null) {
                ImageReceiver imageReceiver9 = sg8Var.f;
                canvas.translate(imageReceiver9.O0, imageReceiver9.P0);
                vna vnaVar = sg8Var.k;
                rg8 rg8Var = sg8Var.d;
                ImageReceiver imageReceiver10 = sg8Var.f;
                vnaVar.c(canvas, rg8Var, (int) imageReceiver10.Q0, (int) imageReceiver10.R0, 1.0f, false);
            } else {
                wnaVar.h(im2.p(-1, (int) (sg8Var.f.getAlpha() * 82.875f)));
                ImageReceiver imageReceiver11 = sg8Var.f;
                wnaVar.setBounds((int) imageReceiver11.O0, (int) imageReceiver11.P0, (int) imageReceiver11.v(), (int) sg8Var.f.w());
                wnaVar.draw(canvas);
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
        qg8 qg8Var;
        sg8 sg8Var = this.f;
        float[] fArr = sg8Var.Q;
        if (sg8Var.C == null) {
            float f3 = sg8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                sg8Var.P = f4;
                if (f4 > 1.0f) {
                    sg8Var.P = 1.0f;
                } else {
                    sg8Var.f();
                }
            }
        }
        float interpolation = q33.f.getInterpolation(sg8Var.P) * sg8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation == 1.0f || (qg8Var = sg8Var.F) == null) {
            a(canvas);
            super.dispatchDraw(canvas);
            f = 0.0f;
            f2 = measuredHeight;
        } else {
            qg8Var.a(fArr);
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
        sg8Var.d(canvas, 1.0f - interpolation, sg8Var.o - getLeft(), sg8Var.p - getTop(), f, f2);
    }
}

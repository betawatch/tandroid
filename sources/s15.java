// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.RuntimeShader;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s15 extends oyh {
    public final RenderNode a = mu1.s();
    public final RuntimeShader b = gd.d();
    public int c = -1;
    public int d = -1;
    public int e;
    public RenderEffect[] f;
    public float[] g;
    public float[] h;
    public final /* synthetic */ t15 i;

    public s15(t15 t15Var) {
        this.i = t15Var;
    }

    @Override // oyh
    public final void a(Rect rect, RectF rectF) {
        float f;
        float f2;
        int i;
        o15 o15Var;
        int i2;
        float f3;
        float f4;
        int i3;
        int a;
        int a2;
        int h;
        int h2;
        t15 t15Var = this.i;
        o15 o15Var2 = t15Var.h;
        int i4 = (o15Var2 == null || !o15Var2.i() || o15Var2.g() <= 0) ? 0 : 1;
        if (i4 != 0) {
            int g = o15Var2.g();
            float f5 = i4 * g;
            f = t15.k(rectF.left, o15Var2.h(), g) - f5;
            f2 = t15.k(rectF.top, o15Var2.a(), g) - f5;
            i = g;
        } else {
            f = rectF.left;
            f2 = rectF.top;
            i = 1;
        }
        int i5 = i4;
        float f6 = f2;
        float f7 = f - rectF.left;
        float f8 = f6 - rectF.top;
        float f9 = i;
        int ceil = ((int) Math.ceil((rectF.right - f) / f9)) + i5;
        int ceil2 = ((int) Math.ceil((rectF.bottom - f6) / f9)) + i5;
        if (!t15Var.w && this.c == rect.width() && this.d == rect.height() && this.e == i) {
            o15Var = o15Var2;
            f4 = f6;
            i2 = ceil;
            f3 = f9;
            i3 = ceil2;
        } else {
            int i6 = t15Var.y;
            float height = (i6 == 1 || i6 == 4) ? rect.height() : rect.width();
            RuntimeShader runtimeShader = this.b;
            u15 u15Var = t15Var.H;
            u15Var.getClass();
            o15Var = o15Var2;
            i2 = ceil;
            f3 = f9;
            f4 = f6;
            i3 = ceil2;
            runtimeShader.setInputShader("alphaMask", t15Var.l(u15Var, height, 0.0f, -1, i));
            RuntimeShader runtimeShader2 = this.b;
            u15 u15Var2 = t15Var.I;
            u15Var2.getClass();
            runtimeShader2.setInputShader("overlay", t15Var.l(u15Var2, height, 0.0f, t15Var.L, i));
            this.b.setFloatUniform("background_color_premultiplied", Color.red(t15Var.L) / 255.0f, Color.green(t15Var.L) / 255.0f, Color.blue(t15Var.L) / 255.0f, 1.0f);
            this.c = rect.width();
            this.d = rect.height();
            this.e = i;
            int i7 = i * i;
            RenderEffect[] renderEffectArr = this.f;
            if (renderEffectArr == null || renderEffectArr.length != i7) {
                this.f = new RenderEffect[i7];
                this.g = new float[i7];
                this.h = new float[i7];
            } else {
                Arrays.fill(renderEffectArr, (Object) null);
            }
        }
        int i8 = (((i5 == 0 || (a2 = (a = o15Var.a()) % i) == 0) ? 0 : (((a ^ i) >> 31) | 1) > 0 ? a2 : a2 + i) * i) + ((i5 == 0 || (h2 = (h = o15Var.h()) % i) == 0) ? 0 : (((h ^ i) >> 31) | 1) > 0 ? h2 : h2 + i);
        float f10 = f7 / f3;
        float f11 = f8 / f3;
        RenderEffect renderEffect = this.f[i8];
        if (renderEffect == null || this.g[i8] != f10 || this.h[i8] != f11) {
            this.b.setFloatUniform("shader_offset", f10, f11);
            renderEffect = RenderEffect.createRuntimeShaderEffect(this.b, "content");
            this.f[i8] = renderEffect;
            this.g[i8] = f10;
            this.h[i8] = f11;
        }
        this.a.setPosition(0, 0, i2, i3);
        this.a.setPivotX(0.0f);
        this.a.setPivotY(0.0f);
        this.a.setScaleX(f3);
        this.a.setScaleY(f3);
        this.a.setTranslationX(f7);
        this.a.setTranslationY(f8);
        RecordingCanvas beginRecording = this.a.beginRecording();
        if (i5 != 0) {
            t15Var.h.e(f, f4, i, beginRecording, rectF);
        } else {
            beginRecording.save();
            beginRecording.translate(-rectF.left, -rectF.top);
            t15Var.f.f(rectF.left, rectF.top, rectF.right, rectF.bottom, beginRecording);
            beginRecording.restore();
        }
        this.a.endRecording();
        this.a.setRenderEffect(renderEffect);
        t15Var.w = false;
    }

    @Override // oyh
    public final void b() {
        this.a.discardDisplayList();
        this.c = -1;
    }

    @Override // oyh
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // oyh
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // oyh
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}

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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class o35 extends qyh {
    public final RenderNode a = yu1.s();
    public final RuntimeShader b = gd.d();
    public int c = -1;
    public int d = -1;
    public int e;
    public RenderEffect[] f;
    public float[] g;
    public float[] h;
    public final /* synthetic */ p35 i;

    public o35(p35 p35Var) {
        this.i = p35Var;
    }

    @Override // qyh
    public final void a(Rect rect, RectF rectF) {
        float f;
        float f2;
        int i;
        k35 k35Var;
        int i2;
        float f3;
        float f4;
        int i3;
        int a;
        int a2;
        int h;
        int h2;
        p35 p35Var = this.i;
        k35 k35Var2 = p35Var.h;
        int i4 = (k35Var2 == null || !k35Var2.i() || k35Var2.g() <= 0) ? 0 : 1;
        if (i4 != 0) {
            int g = k35Var2.g();
            float f5 = i4 * g;
            f = p35.k(rectF.left, k35Var2.h(), g) - f5;
            f2 = p35.k(rectF.top, k35Var2.a(), g) - f5;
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
        if (!p35Var.w && this.c == rect.width() && this.d == rect.height() && this.e == i) {
            k35Var = k35Var2;
            f4 = f6;
            i2 = ceil;
            f3 = f9;
            i3 = ceil2;
        } else {
            int i6 = p35Var.y;
            float height = (i6 == 1 || i6 == 4) ? rect.height() : rect.width();
            RuntimeShader runtimeShader = this.b;
            q35 q35Var = p35Var.H;
            q35Var.getClass();
            k35Var = k35Var2;
            i2 = ceil;
            f3 = f9;
            f4 = f6;
            i3 = ceil2;
            runtimeShader.setInputShader("alphaMask", p35Var.l(q35Var, height, 0.0f, -1, i));
            RuntimeShader runtimeShader2 = this.b;
            q35 q35Var2 = p35Var.I;
            q35Var2.getClass();
            runtimeShader2.setInputShader("overlay", p35Var.l(q35Var2, height, 0.0f, p35Var.L, i));
            this.b.setFloatUniform("background_color_premultiplied", Color.red(p35Var.L) / 255.0f, Color.green(p35Var.L) / 255.0f, Color.blue(p35Var.L) / 255.0f, 1.0f);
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
        int i8 = (((i5 == 0 || (a2 = (a = k35Var.a()) % i) == 0) ? 0 : (((a ^ i) >> 31) | 1) > 0 ? a2 : a2 + i) * i) + ((i5 == 0 || (h2 = (h = k35Var.h()) % i) == 0) ? 0 : (((h ^ i) >> 31) | 1) > 0 ? h2 : h2 + i);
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
            p35Var.h.e(f, f4, i, beginRecording, rectF);
        } else {
            beginRecording.save();
            beginRecording.translate(-rectF.left, -rectF.top);
            p35Var.f.f(rectF.left, rectF.top, rectF.right, rectF.bottom, beginRecording);
            beginRecording.restore();
        }
        this.a.endRecording();
        this.a.setRenderEffect(renderEffect);
        p35Var.w = false;
    }

    @Override // qyh
    public final void b() {
        this.a.discardDisplayList();
        this.c = -1;
    }

    @Override // qyh
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // qyh
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // qyh
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}

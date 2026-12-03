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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class j25 extends pue {
    public final RenderNode a = wl1.q();
    public final RuntimeShader b = dc.d();
    public int c = -1;
    public int d = -1;
    public int e;
    public RenderEffect[] f;
    public float[] g;
    public float[] h;
    public final /* synthetic */ k25 i;

    public j25(k25 k25Var) {
        this.i = k25Var;
    }

    @Override // pue
    public final void a(Rect rect, RectF rectF) {
        float f;
        float f2;
        int i;
        f25 f25Var;
        int i2;
        float f3;
        float f4;
        int i3;
        int a;
        int a2;
        int g;
        int g2;
        k25 k25Var = this.i;
        f25 f25Var2 = k25Var.h;
        int i4 = (f25Var2 == null || !f25Var2.h() || f25Var2.f() <= 0) ? 0 : 1;
        if (i4 != 0) {
            int f5 = f25Var2.f();
            float f6 = i4 * f5;
            f = k25.k(rectF.left, f25Var2.g(), f5) - f6;
            f2 = k25.k(rectF.top, f25Var2.a(), f5) - f6;
            i = f5;
        } else {
            f = rectF.left;
            f2 = rectF.top;
            i = 1;
        }
        int i5 = i4;
        float f7 = f2;
        float f8 = f - rectF.left;
        float f9 = f7 - rectF.top;
        float f10 = i;
        int ceil = ((int) Math.ceil((rectF.right - f) / f10)) + i5;
        int ceil2 = ((int) Math.ceil((rectF.bottom - f7) / f10)) + i5;
        if (!k25Var.w && this.c == rect.width() && this.d == rect.height() && this.e == i) {
            f25Var = f25Var2;
            f4 = f7;
            i2 = ceil;
            f3 = f10;
            i3 = ceil2;
        } else {
            int i6 = k25Var.y;
            float height = (i6 == 1 || i6 == 4) ? rect.height() : rect.width();
            RuntimeShader runtimeShader = this.b;
            l25 l25Var = k25Var.E;
            l25Var.getClass();
            f25Var = f25Var2;
            i2 = ceil;
            f3 = f10;
            f4 = f7;
            i3 = ceil2;
            runtimeShader.setInputShader("alphaMask", k25Var.l(l25Var, height, 0.0f, -1, i));
            RuntimeShader runtimeShader2 = this.b;
            l25 l25Var2 = k25Var.F;
            l25Var2.getClass();
            runtimeShader2.setInputShader("overlay", k25Var.l(l25Var2, height, 0.0f, k25Var.I, i));
            this.b.setFloatUniform("background_color_premultiplied", Color.red(k25Var.I) / 255.0f, Color.green(k25Var.I) / 255.0f, Color.blue(k25Var.I) / 255.0f, 1.0f);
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
        int i8 = (((i5 == 0 || (a2 = (a = f25Var.a()) % i) == 0) ? 0 : (((a ^ i) >> 31) | 1) > 0 ? a2 : a2 + i) * i) + ((i5 == 0 || (g2 = (g = f25Var.g()) % i) == 0) ? 0 : (((g ^ i) >> 31) | 1) > 0 ? g2 : g2 + i);
        float f11 = f8 / f3;
        float f12 = f9 / f3;
        RenderEffect renderEffect = this.f[i8];
        if (renderEffect == null || this.g[i8] != f11 || this.h[i8] != f12) {
            this.b.setFloatUniform("shader_offset", f11, f12);
            renderEffect = RenderEffect.createRuntimeShaderEffect(this.b, "content");
            this.f[i8] = renderEffect;
            this.g[i8] = f11;
            this.h[i8] = f12;
        }
        this.a.setPosition(0, 0, i2, i3);
        this.a.setPivotX(0.0f);
        this.a.setPivotY(0.0f);
        this.a.setScaleX(f3);
        this.a.setScaleY(f3);
        this.a.setTranslationX(f8);
        this.a.setTranslationY(f9);
        RecordingCanvas beginRecording = this.a.beginRecording();
        if (i5 != 0) {
            k25Var.h.d(f, f4, i, beginRecording, rectF);
        } else {
            beginRecording.save();
            beginRecording.translate(-rectF.left, -rectF.top);
            k25Var.f.e(rectF.left, rectF.top, rectF.right, rectF.bottom, beginRecording);
            beginRecording.restore();
        }
        this.a.endRecording();
        this.a.setRenderEffect(renderEffect);
        k25Var.w = false;
    }

    @Override // pue
    public final void b() {
        this.a.discardDisplayList();
        this.c = -1;
    }

    @Override // pue
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // pue
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // pue
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}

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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class c55 extends j2f {
    public final RenderNode a = bw1.s();
    public final RuntimeShader b = gc.d();
    public int c = -1;
    public int d = -1;
    public int e;
    public RenderEffect[] f;
    public float[] g;
    public float[] h;
    public final /* synthetic */ d55 i;

    public c55(d55 d55Var) {
        this.i = d55Var;
    }

    @Override // j2f
    public final void a(Rect rect, RectF rectF) {
        float f;
        float f2;
        int i;
        y45 y45Var;
        int i2;
        float f3;
        float f4;
        int i3;
        int a;
        int a2;
        int h;
        int h2;
        d55 d55Var = this.i;
        y45 y45Var2 = d55Var.h;
        int i4 = (y45Var2 == null || !y45Var2.i() || y45Var2.g() <= 0) ? 0 : 1;
        if (i4 != 0) {
            int g = y45Var2.g();
            float f5 = i4 * g;
            f = d55.k(rectF.left, y45Var2.h(), g) - f5;
            f2 = d55.k(rectF.top, y45Var2.a(), g) - f5;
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
        if (!d55Var.w && this.c == rect.width() && this.d == rect.height() && this.e == i) {
            y45Var = y45Var2;
            f4 = f6;
            i2 = ceil;
            f3 = f9;
            i3 = ceil2;
        } else {
            int i6 = d55Var.y;
            float height = (i6 == 1 || i6 == 4) ? rect.height() : rect.width();
            RuntimeShader runtimeShader = this.b;
            e55 e55Var = d55Var.E;
            e55Var.getClass();
            y45Var = y45Var2;
            i2 = ceil;
            f3 = f9;
            f4 = f6;
            i3 = ceil2;
            runtimeShader.setInputShader("alphaMask", d55Var.l(e55Var, height, 0.0f, -1, i));
            RuntimeShader runtimeShader2 = this.b;
            e55 e55Var2 = d55Var.F;
            e55Var2.getClass();
            runtimeShader2.setInputShader("overlay", d55Var.l(e55Var2, height, 0.0f, d55Var.I, i));
            this.b.setFloatUniform("background_color_premultiplied", Color.red(d55Var.I) / 255.0f, Color.green(d55Var.I) / 255.0f, Color.blue(d55Var.I) / 255.0f, 1.0f);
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
        int i8 = (((i5 == 0 || (a2 = (a = y45Var.a()) % i) == 0) ? 0 : (((a ^ i) >> 31) | 1) > 0 ? a2 : a2 + i) * i) + ((i5 == 0 || (h2 = (h = y45Var.h()) % i) == 0) ? 0 : (((h ^ i) >> 31) | 1) > 0 ? h2 : h2 + i);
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
            d55Var.h.e(f, f4, i, beginRecording, rectF);
        } else {
            beginRecording.save();
            beginRecording.translate(-rectF.left, -rectF.top);
            d55Var.f.f(rectF.left, rectF.top, rectF.right, rectF.bottom, beginRecording);
            beginRecording.restore();
        }
        this.a.endRecording();
        this.a.setRenderEffect(renderEffect);
        d55Var.w = false;
    }

    @Override // j2f
    public final void b() {
        this.a.discardDisplayList();
        this.c = -1;
    }

    @Override // j2f
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // j2f
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // j2f
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}

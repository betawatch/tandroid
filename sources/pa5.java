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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class pa5 extends ncf {
    public final RenderNode a = ay1.s();
    public final RuntimeShader b = id.d();
    public int c = -1;
    public int d = -1;
    public int e;
    public RenderEffect[] f;
    public float[] g;
    public float[] h;
    public final /* synthetic */ qa5 i;

    public pa5(qa5 qa5Var) {
        this.i = qa5Var;
    }

    @Override // ncf
    public final void a(Rect rect, RectF rectF) {
        float f;
        float f2;
        int i;
        la5 la5Var;
        int i2;
        float f3;
        float f4;
        int i3;
        int a;
        int a2;
        int g;
        int g2;
        qa5 qa5Var = this.i;
        la5 la5Var2 = qa5Var.h;
        int i4 = (la5Var2 == null || !la5Var2.i() || la5Var2.e() <= 0) ? 0 : 1;
        if (i4 != 0) {
            int e = la5Var2.e();
            float f5 = i4 * e;
            f = qa5.k(rectF.left, la5Var2.g(), e) - f5;
            f2 = qa5.k(rectF.top, la5Var2.a(), e) - f5;
            i = e;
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
        if (!qa5Var.w && this.c == rect.width() && this.d == rect.height() && this.e == i) {
            la5Var = la5Var2;
            f4 = f6;
            i2 = ceil;
            f3 = f9;
            i3 = ceil2;
        } else {
            int i6 = qa5Var.y;
            float height = (i6 == 1 || i6 == 4) ? rect.height() : rect.width();
            RuntimeShader runtimeShader = this.b;
            ra5 ra5Var = qa5Var.H;
            ra5Var.getClass();
            la5Var = la5Var2;
            i2 = ceil;
            f3 = f9;
            f4 = f6;
            i3 = ceil2;
            runtimeShader.setInputShader("alphaMask", qa5Var.l(ra5Var, height, 0.0f, -1, i));
            RuntimeShader runtimeShader2 = this.b;
            ra5 ra5Var2 = qa5Var.I;
            ra5Var2.getClass();
            runtimeShader2.setInputShader("overlay", qa5Var.l(ra5Var2, height, 0.0f, qa5Var.L, i));
            this.b.setFloatUniform("background_color_premultiplied", Color.red(qa5Var.L) / 255.0f, Color.green(qa5Var.L) / 255.0f, Color.blue(qa5Var.L) / 255.0f, 1.0f);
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
        int i8 = (((i5 == 0 || (a2 = (a = la5Var.a()) % i) == 0) ? 0 : (((a ^ i) >> 31) | 1) > 0 ? a2 : a2 + i) * i) + ((i5 == 0 || (g2 = (g = la5Var.g()) % i) == 0) ? 0 : (((g ^ i) >> 31) | 1) > 0 ? g2 : g2 + i);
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
            qa5Var.h.d(f, f4, i, beginRecording, rectF);
        } else {
            beginRecording.save();
            beginRecording.translate(-rectF.left, -rectF.top);
            qa5Var.f.h(rectF.left, rectF.top, rectF.right, rectF.bottom, beginRecording);
            beginRecording.restore();
        }
        this.a.endRecording();
        this.a.setRenderEffect(renderEffect);
        qa5Var.w = false;
    }

    @Override // ncf
    public final void b() {
        this.a.discardDisplayList();
        this.c = -1;
    }

    @Override // ncf
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // ncf
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // ncf
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}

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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class k25 extends oue {
    public final RenderNode a = xl1.q();
    public final RuntimeShader b = dc.d();
    public int c = -1;
    public int d = -1;
    public int e;
    public RenderEffect[] f;
    public float[] g;
    public float[] h;
    public final /* synthetic */ l25 i;

    public k25(l25 l25Var) {
        this.i = l25Var;
    }

    @Override // oue
    public final void a(Rect rect, RectF rectF) {
        float f;
        float f2;
        int i;
        g25 g25Var;
        int i2;
        float f3;
        float f4;
        int i3;
        int a;
        int a2;
        int g;
        int g2;
        l25 l25Var = this.i;
        g25 g25Var2 = l25Var.h;
        int i4 = (g25Var2 == null || !g25Var2.h() || g25Var2.f() <= 0) ? 0 : 1;
        if (i4 != 0) {
            int f5 = g25Var2.f();
            float f6 = i4 * f5;
            f = l25.k(rectF.left, g25Var2.g(), f5) - f6;
            f2 = l25.k(rectF.top, g25Var2.a(), f5) - f6;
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
        if (!l25Var.w && this.c == rect.width() && this.d == rect.height() && this.e == i) {
            g25Var = g25Var2;
            f4 = f7;
            i2 = ceil;
            f3 = f10;
            i3 = ceil2;
        } else {
            int i6 = l25Var.y;
            float height = (i6 == 1 || i6 == 4) ? rect.height() : rect.width();
            RuntimeShader runtimeShader = this.b;
            m25 m25Var = l25Var.E;
            m25Var.getClass();
            g25Var = g25Var2;
            i2 = ceil;
            f3 = f10;
            f4 = f7;
            i3 = ceil2;
            runtimeShader.setInputShader("alphaMask", l25Var.l(m25Var, height, 0.0f, -1, i));
            RuntimeShader runtimeShader2 = this.b;
            m25 m25Var2 = l25Var.F;
            m25Var2.getClass();
            runtimeShader2.setInputShader("overlay", l25Var.l(m25Var2, height, 0.0f, l25Var.I, i));
            this.b.setFloatUniform("background_color_premultiplied", Color.red(l25Var.I) / 255.0f, Color.green(l25Var.I) / 255.0f, Color.blue(l25Var.I) / 255.0f, 1.0f);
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
        int i8 = (((i5 == 0 || (a2 = (a = g25Var.a()) % i) == 0) ? 0 : (((a ^ i) >> 31) | 1) > 0 ? a2 : a2 + i) * i) + ((i5 == 0 || (g2 = (g = g25Var.g()) % i) == 0) ? 0 : (((g ^ i) >> 31) | 1) > 0 ? g2 : g2 + i);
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
            l25Var.h.d(f, f4, i, beginRecording, rectF);
        } else {
            beginRecording.save();
            beginRecording.translate(-rectF.left, -rectF.top);
            l25Var.f.e(rectF.left, rectF.top, rectF.right, rectF.bottom, beginRecording);
            beginRecording.restore();
        }
        this.a.endRecording();
        this.a.setRenderEffect(renderEffect);
        l25Var.w = false;
    }

    @Override // oue
    public final void b() {
        this.a.discardDisplayList();
        this.c = -1;
    }

    @Override // oue
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // oue
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // oue
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}

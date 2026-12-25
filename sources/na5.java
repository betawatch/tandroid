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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class na5 extends fbf {
    public final RenderNode a = yx1.s();
    public final RuntimeShader b = id.d();
    public int c = -1;
    public int d = -1;
    public int e;
    public RenderEffect[] f;
    public float[] g;
    public float[] h;
    public final /* synthetic */ oa5 i;

    public na5(oa5 oa5Var) {
        this.i = oa5Var;
    }

    @Override // fbf
    public final void a(Rect rect, RectF rectF) {
        float f;
        float f2;
        int i;
        ja5 ja5Var;
        int i2;
        float f3;
        float f4;
        int i3;
        int a;
        int a2;
        int g;
        int g2;
        oa5 oa5Var = this.i;
        ja5 ja5Var2 = oa5Var.h;
        int i4 = (ja5Var2 == null || !ja5Var2.i() || ja5Var2.e() <= 0) ? 0 : 1;
        if (i4 != 0) {
            int e = ja5Var2.e();
            float f5 = i4 * e;
            f = oa5.k(rectF.left, ja5Var2.g(), e) - f5;
            f2 = oa5.k(rectF.top, ja5Var2.a(), e) - f5;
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
        if (!oa5Var.w && this.c == rect.width() && this.d == rect.height() && this.e == i) {
            ja5Var = ja5Var2;
            f4 = f6;
            i2 = ceil;
            f3 = f9;
            i3 = ceil2;
        } else {
            int i6 = oa5Var.y;
            float height = (i6 == 1 || i6 == 4) ? rect.height() : rect.width();
            RuntimeShader runtimeShader = this.b;
            pa5 pa5Var = oa5Var.H;
            pa5Var.getClass();
            ja5Var = ja5Var2;
            i2 = ceil;
            f3 = f9;
            f4 = f6;
            i3 = ceil2;
            runtimeShader.setInputShader("alphaMask", oa5Var.l(pa5Var, height, 0.0f, -1, i));
            RuntimeShader runtimeShader2 = this.b;
            pa5 pa5Var2 = oa5Var.I;
            pa5Var2.getClass();
            runtimeShader2.setInputShader("overlay", oa5Var.l(pa5Var2, height, 0.0f, oa5Var.L, i));
            this.b.setFloatUniform("background_color_premultiplied", Color.red(oa5Var.L) / 255.0f, Color.green(oa5Var.L) / 255.0f, Color.blue(oa5Var.L) / 255.0f, 1.0f);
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
        int i8 = (((i5 == 0 || (a2 = (a = ja5Var.a()) % i) == 0) ? 0 : (((a ^ i) >> 31) | 1) > 0 ? a2 : a2 + i) * i) + ((i5 == 0 || (g2 = (g = ja5Var.g()) % i) == 0) ? 0 : (((g ^ i) >> 31) | 1) > 0 ? g2 : g2 + i);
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
            oa5Var.h.d(f, f4, i, beginRecording, rectF);
        } else {
            beginRecording.save();
            beginRecording.translate(-rectF.left, -rectF.top);
            oa5Var.f.h(rectF.left, rectF.top, rectF.right, rectF.bottom, beginRecording);
            beginRecording.restore();
        }
        this.a.endRecording();
        this.a.setRenderEffect(renderEffect);
        oa5Var.w = false;
    }

    @Override // fbf
    public final void b() {
        this.a.discardDisplayList();
        this.c = -1;
    }

    @Override // fbf
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // fbf
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // fbf
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}

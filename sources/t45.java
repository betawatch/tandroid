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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class t45 extends kze {
    public final RenderNode a = iw1.q();
    public final RuntimeShader b = gc.d();
    public int c = -1;
    public int d = -1;
    public int e;
    public RenderEffect[] f;
    public float[] g;
    public float[] h;
    public final /* synthetic */ u45 i;

    public t45(u45 u45Var) {
        this.i = u45Var;
    }

    @Override // kze
    public final void a(Rect rect, RectF rectF) {
        float f;
        float f2;
        int i;
        p45 p45Var;
        int i2;
        float f3;
        float f4;
        int i3;
        int a;
        int a2;
        int f5;
        int f6;
        u45 u45Var = this.i;
        p45 p45Var2 = u45Var.h;
        int i4 = (p45Var2 == null || !p45Var2.g() || p45Var2.e() <= 0) ? 0 : 1;
        if (i4 != 0) {
            int e = p45Var2.e();
            float f7 = i4 * e;
            f = u45.k(rectF.left, p45Var2.f(), e) - f7;
            f2 = u45.k(rectF.top, p45Var2.a(), e) - f7;
            i = e;
        } else {
            f = rectF.left;
            f2 = rectF.top;
            i = 1;
        }
        int i5 = i4;
        float f8 = f2;
        float f9 = f - rectF.left;
        float f10 = f8 - rectF.top;
        float f11 = i;
        int ceil = ((int) Math.ceil((rectF.right - f) / f11)) + i5;
        int ceil2 = ((int) Math.ceil((rectF.bottom - f8) / f11)) + i5;
        if (!u45Var.w && this.c == rect.width() && this.d == rect.height() && this.e == i) {
            p45Var = p45Var2;
            f4 = f8;
            i2 = ceil;
            f3 = f11;
            i3 = ceil2;
        } else {
            int i6 = u45Var.y;
            float height = (i6 == 1 || i6 == 4) ? rect.height() : rect.width();
            RuntimeShader runtimeShader = this.b;
            v45 v45Var = u45Var.E;
            v45Var.getClass();
            p45Var = p45Var2;
            i2 = ceil;
            f3 = f11;
            f4 = f8;
            i3 = ceil2;
            runtimeShader.setInputShader("alphaMask", u45Var.l(v45Var, height, 0.0f, -1, i));
            RuntimeShader runtimeShader2 = this.b;
            v45 v45Var2 = u45Var.F;
            v45Var2.getClass();
            runtimeShader2.setInputShader("overlay", u45Var.l(v45Var2, height, 0.0f, u45Var.I, i));
            this.b.setFloatUniform("background_color_premultiplied", Color.red(u45Var.I) / 255.0f, Color.green(u45Var.I) / 255.0f, Color.blue(u45Var.I) / 255.0f, 1.0f);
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
        int i8 = (((i5 == 0 || (a2 = (a = p45Var.a()) % i) == 0) ? 0 : (((a ^ i) >> 31) | 1) > 0 ? a2 : a2 + i) * i) + ((i5 == 0 || (f6 = (f5 = p45Var.f()) % i) == 0) ? 0 : (((f5 ^ i) >> 31) | 1) > 0 ? f6 : f6 + i);
        float f12 = f9 / f3;
        float f13 = f10 / f3;
        RenderEffect renderEffect = this.f[i8];
        if (renderEffect == null || this.g[i8] != f12 || this.h[i8] != f13) {
            this.b.setFloatUniform("shader_offset", f12, f13);
            renderEffect = RenderEffect.createRuntimeShaderEffect(this.b, "content");
            this.f[i8] = renderEffect;
            this.g[i8] = f12;
            this.h[i8] = f13;
        }
        this.a.setPosition(0, 0, i2, i3);
        this.a.setPivotX(0.0f);
        this.a.setPivotY(0.0f);
        this.a.setScaleX(f3);
        this.a.setScaleY(f3);
        this.a.setTranslationX(f9);
        this.a.setTranslationY(f10);
        RecordingCanvas beginRecording = this.a.beginRecording();
        if (i5 != 0) {
            u45Var.h.d(f, f4, i, beginRecording, rectF);
        } else {
            beginRecording.save();
            beginRecording.translate(-rectF.left, -rectF.top);
            u45Var.f.J(rectF.left, rectF.top, rectF.right, rectF.bottom, beginRecording);
            beginRecording.restore();
        }
        this.a.endRecording();
        this.a.setRenderEffect(renderEffect);
        u45Var.w = false;
    }

    @Override // kze
    public final void b() {
        this.a.discardDisplayList();
        this.c = -1;
    }

    @Override // kze
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // kze
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // kze
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}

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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class r45 extends ize {
    public final RenderNode a = iw1.q();
    public final RuntimeShader b = gc.d();
    public int c = -1;
    public int d = -1;
    public int e;
    public RenderEffect[] f;
    public float[] g;
    public float[] h;
    public final /* synthetic */ s45 i;

    public r45(s45 s45Var) {
        this.i = s45Var;
    }

    @Override // ize
    public final void a(Rect rect, RectF rectF) {
        float f;
        float f2;
        int i;
        n45 n45Var;
        int i2;
        float f3;
        float f4;
        int i3;
        int a;
        int a2;
        int f5;
        int f6;
        s45 s45Var = this.i;
        n45 n45Var2 = s45Var.h;
        int i4 = (n45Var2 == null || !n45Var2.g() || n45Var2.e() <= 0) ? 0 : 1;
        if (i4 != 0) {
            int e = n45Var2.e();
            float f7 = i4 * e;
            f = s45.k(rectF.left, n45Var2.f(), e) - f7;
            f2 = s45.k(rectF.top, n45Var2.a(), e) - f7;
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
        if (!s45Var.w && this.c == rect.width() && this.d == rect.height() && this.e == i) {
            n45Var = n45Var2;
            f4 = f8;
            i2 = ceil;
            f3 = f11;
            i3 = ceil2;
        } else {
            int i6 = s45Var.y;
            float height = (i6 == 1 || i6 == 4) ? rect.height() : rect.width();
            RuntimeShader runtimeShader = this.b;
            t45 t45Var = s45Var.E;
            t45Var.getClass();
            n45Var = n45Var2;
            i2 = ceil;
            f3 = f11;
            f4 = f8;
            i3 = ceil2;
            runtimeShader.setInputShader("alphaMask", s45Var.l(t45Var, height, 0.0f, -1, i));
            RuntimeShader runtimeShader2 = this.b;
            t45 t45Var2 = s45Var.F;
            t45Var2.getClass();
            runtimeShader2.setInputShader("overlay", s45Var.l(t45Var2, height, 0.0f, s45Var.I, i));
            this.b.setFloatUniform("background_color_premultiplied", Color.red(s45Var.I) / 255.0f, Color.green(s45Var.I) / 255.0f, Color.blue(s45Var.I) / 255.0f, 1.0f);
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
        int i8 = (((i5 == 0 || (a2 = (a = n45Var.a()) % i) == 0) ? 0 : (((a ^ i) >> 31) | 1) > 0 ? a2 : a2 + i) * i) + ((i5 == 0 || (f6 = (f5 = n45Var.f()) % i) == 0) ? 0 : (((f5 ^ i) >> 31) | 1) > 0 ? f6 : f6 + i);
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
            s45Var.h.d(f, f4, i, beginRecording, rectF);
        } else {
            beginRecording.save();
            beginRecording.translate(-rectF.left, -rectF.top);
            s45Var.f.J(rectF.left, rectF.top, rectF.right, rectF.bottom, beginRecording);
            beginRecording.restore();
        }
        this.a.endRecording();
        this.a.setRenderEffect(renderEffect);
        s45Var.w = false;
    }

    @Override // ize
    public final void b() {
        this.a.discardDisplayList();
        this.c = -1;
    }

    @Override // ize
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // ize
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // ize
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}

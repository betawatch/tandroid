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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class o45 extends wye {
    public final RenderNode a = iw1.q();
    public final RuntimeShader b = gc.d();
    public int c = -1;
    public int d = -1;
    public int e;
    public RenderEffect[] f;
    public float[] g;
    public float[] h;
    public final /* synthetic */ p45 i;

    public o45(p45 p45Var) {
        this.i = p45Var;
    }

    @Override // wye
    public final void a(Rect rect, RectF rectF) {
        float f;
        float f2;
        int i;
        k45 k45Var;
        int i2;
        float f3;
        float f4;
        int i3;
        int a;
        int a2;
        int f5;
        int f6;
        p45 p45Var = this.i;
        k45 k45Var2 = p45Var.h;
        int i4 = (k45Var2 == null || !k45Var2.g() || k45Var2.e() <= 0) ? 0 : 1;
        if (i4 != 0) {
            int e = k45Var2.e();
            float f7 = i4 * e;
            f = p45.k(rectF.left, k45Var2.f(), e) - f7;
            f2 = p45.k(rectF.top, k45Var2.a(), e) - f7;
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
        if (!p45Var.w && this.c == rect.width() && this.d == rect.height() && this.e == i) {
            k45Var = k45Var2;
            f4 = f8;
            i2 = ceil;
            f3 = f11;
            i3 = ceil2;
        } else {
            int i6 = p45Var.y;
            float height = (i6 == 1 || i6 == 4) ? rect.height() : rect.width();
            RuntimeShader runtimeShader = this.b;
            q45 q45Var = p45Var.E;
            q45Var.getClass();
            k45Var = k45Var2;
            i2 = ceil;
            f3 = f11;
            f4 = f8;
            i3 = ceil2;
            runtimeShader.setInputShader("alphaMask", p45Var.l(q45Var, height, 0.0f, -1, i));
            RuntimeShader runtimeShader2 = this.b;
            q45 q45Var2 = p45Var.F;
            q45Var2.getClass();
            runtimeShader2.setInputShader("overlay", p45Var.l(q45Var2, height, 0.0f, p45Var.I, i));
            this.b.setFloatUniform("background_color_premultiplied", Color.red(p45Var.I) / 255.0f, Color.green(p45Var.I) / 255.0f, Color.blue(p45Var.I) / 255.0f, 1.0f);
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
        int i8 = (((i5 == 0 || (a2 = (a = k45Var.a()) % i) == 0) ? 0 : (((a ^ i) >> 31) | 1) > 0 ? a2 : a2 + i) * i) + ((i5 == 0 || (f6 = (f5 = k45Var.f()) % i) == 0) ? 0 : (((f5 ^ i) >> 31) | 1) > 0 ? f6 : f6 + i);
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
            p45Var.h.d(f, f4, i, beginRecording, rectF);
        } else {
            beginRecording.save();
            beginRecording.translate(-rectF.left, -rectF.top);
            p45Var.f.J(rectF.left, rectF.top, rectF.right, rectF.bottom, beginRecording);
            beginRecording.restore();
        }
        this.a.endRecording();
        this.a.setRenderEffect(renderEffect);
        p45Var.w = false;
    }

    @Override // wye
    public final void b() {
        this.a.discardDisplayList();
        this.c = -1;
    }

    @Override // wye
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // wye
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // wye
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}

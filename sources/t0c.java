// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.RuntimeShader;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class t0c {
    public float b;
    public float c;
    public RuntimeShader j;
    public Paint k;
    public Paint l;
    public final /* synthetic */ u0c m;
    public final int[] a = {1, 2, 4, 8, 16, 32, 64, 128};
    public final s0c[] d = new s0c[2];
    public final s0c[] e = new s0c[2];
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    public final RectF h = new RectF();
    public final RectF i = new RectF();

    public t0c(u0c u0cVar) {
        this.m = u0cVar;
    }

    public static void a(Canvas canvas, RenderNode renderNode, float f, float f2, float f3, float f4, float f5, float f6) {
        if (f3 <= 0.0f) {
            return;
        }
        renderNode.setPivotX(f5);
        renderNode.setPivotY(f6);
        renderNode.setScaleX(f4);
        renderNode.setScaleY(f4);
        renderNode.setTranslationX(f);
        renderNode.setTranslationY(f2);
        renderNode.setAlpha(f3);
        canvas.drawRenderNode(renderNode);
    }

    public static void e(float f, RectF rectF, RectF rectF2, RectF rectF3) {
        rectF.set(bm.U1(rectF2.left, rectF3.left, f), bm.U1(rectF2.top, rectF3.top, f), bm.U1(rectF2.right, rectF3.right, f), bm.U1(rectF2.bottom, rectF3.bottom, f));
    }

    public static void f(RectF rectF, s0c s0cVar, RectF rectF2) {
        rectF.setEmpty();
        RectF[] rectFArr = s0cVar.b;
        if (!rectFArr[4].isEmpty()) {
            rectF.set(rectFArr[4]);
        }
        if (!rectFArr[3].isEmpty()) {
            if (rectF.isEmpty()) {
                rectF.set(rectFArr[3]);
            } else {
                rectF.union(rectFArr[3]);
            }
        }
        if (!rectF.isEmpty()) {
            rectF.offset(s0cVar.c, s0cVar.d);
        } else {
            rectF.set(rectF2);
            rectF.inset((rectF2.width() / 2.0f) - 1.0f, (rectF2.height() / 2.0f) - 1.0f);
        }
    }

    public static float g(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v2 */
    public final void b(Canvas canvas) {
        char c;
        float f;
        RectF[] rectFArr;
        float f2;
        char c2;
        float f3;
        Canvas canvas2;
        Canvas canvas3 = canvas;
        float f4 = this.b;
        ?? r10 = 0;
        int i = 0;
        while (true) {
            yd2[] yd2VarArr = this.m.r;
            if (i >= yd2VarArr.length) {
                return;
            }
            yq8 yq8Var = yd2VarArr[i];
            s0c s0cVar = this.d[i];
            s0c s0cVar2 = this.e[i];
            if (yq8Var != 0 && s0cVar != null) {
                RectF[] rectFArr2 = s0cVar.b;
                if (yq8Var.getMessageObject() != null && yq8Var.N1(r10) != null) {
                    fe2 transitionParams = yq8Var.getTransitionParams();
                    if (transitionParams.L0 || transitionParams.H0 || transitionParams.L1 != 1.0f) {
                        transitionParams.e();
                    }
                    s0cVar2.a(yq8Var);
                    RectF[] rectFArr3 = s0cVar2.b;
                    float f5 = (s0cVar2.c + s0cVar2.e) - (s0cVar.c + s0cVar.e);
                    float f6 = (s0cVar2.d + s0cVar2.f) - (s0cVar.d + s0cVar.f);
                    RectF rectF = rectFArr2[r10];
                    RectF rectF2 = this.f;
                    rectF2.set(rectF);
                    rectF2.offset(s0cVar.c, s0cVar.d);
                    RectF rectF3 = rectFArr3[r10];
                    RectF rectF4 = this.g;
                    rectF4.set(rectF3);
                    rectF4.offset(s0cVar2.c, s0cVar2.d);
                    c = r10;
                    if (s0cVar.g) {
                        f = 0.06f;
                    } else {
                        rectF2.set(rectF4);
                        f = 0.06f;
                        rectF2.offset(-f5, -f6);
                        rectF2.inset(rectF2.width() * 0.06f, 0.0f);
                    }
                    if (!s0cVar2.g) {
                        rectF4.set(rectF2);
                        rectF4.offset(f5, f6);
                        rectF4.inset(rectF4.width() * f, 0.0f);
                    }
                    RectF rectF5 = this.h;
                    e(f4, rectF5, rectF2, rectF4);
                    RectF rectF6 = this.i;
                    rectF6.set(rectF5);
                    if (s0cVar.g) {
                        rectFArr = rectFArr3;
                        c(canvas3, s0cVar.a[c], rectFArr2[c], 1.0f - f4);
                    } else {
                        rectFArr = rectFArr3;
                    }
                    if (s0cVar2.g) {
                        c(canvas3, s0cVar2.a[c], rectFArr[c], f4);
                    }
                    if (s0cVar.g) {
                        c2 = 7;
                        f2 = f5;
                        c(canvas3, s0cVar.a[7], rectFArr2[c], 1.0f - g(f4, 0.0f, 0.35f));
                    } else {
                        f2 = f5;
                        c2 = 7;
                    }
                    if (s0cVar2.g) {
                        c(canvas3, s0cVar2.a[c2], rectFArr[c], g(f4, 0.65f, 1.0f));
                    }
                    char c3 = (!s0cVar.g || rectFArr2[1].isEmpty()) ? c : (char) 1;
                    char c4 = (!s0cVar2.g || rectFArr[1].isEmpty()) ? c : (char) 1;
                    if (c3 != 0) {
                        float g = g(f4, 0.0f, 0.6f);
                        rectF2.set(rectFArr2[1]);
                        rectF2.offset(s0cVar.c, s0cVar.d);
                        f(rectF4, s0cVar2, rectF2);
                        e(g, rectF5, rectF2, rectF4);
                        f3 = 1.0f;
                        c(canvas3, s0cVar.a[1], rectFArr2[1], 1.0f - g);
                    } else {
                        f3 = 1.0f;
                    }
                    if (c4 != 0) {
                        float g2 = g(f4, 0.25f, f3);
                        rectF4.set(rectFArr[1]);
                        rectF4.offset(s0cVar2.c, s0cVar2.d);
                        f(rectF2, s0cVar, rectF4);
                        e(g2, rectF5, rectF2, rectF4);
                        c(canvas3, s0cVar2.a[1], rectFArr[1], g2);
                    }
                    a(canvas3, s0cVar.a[2], s0cVar.c, s0cVar.d, 1.0f - g(f4, 0.0f, 0.3f), 1.0f, 0.0f, 0.0f);
                    a(canvas, s0cVar2.a[2], s0cVar2.c, s0cVar2.d, g(f4, 0.6f, 1.0f), 1.0f, 0.0f, 0.0f);
                    a(canvas, s0cVar.a[4], s0cVar.c, s0cVar.d, 1.0f - g(f4, 0.0f, 0.6f), 1.0f, 0.0f, 0.0f);
                    if (rectFArr[4].isEmpty()) {
                        canvas2 = canvas;
                    } else {
                        float g3 = g(f4, 0.4f, 1.0f);
                        canvas2 = canvas;
                        a(canvas2, s0cVar2.a[4], s0cVar2.c, s0cVar2.d, g3, bm.U1(0.5f, 1.0f, g3), rectFArr[4].centerX(), rectFArr[4].centerY());
                    }
                    RectF rectF7 = rectFArr2[3];
                    RectF rectF8 = rectFArr[3];
                    if (rectF7.isEmpty() || rectF8.isEmpty()) {
                        a(canvas2, s0cVar.a[3], s0cVar.c, s0cVar.d, 1.0f - f4, 1.0f, 0.0f, 0.0f);
                        a(canvas, s0cVar2.a[3], s0cVar2.c, s0cVar2.d, f4, 1.0f, 0.0f, 0.0f);
                    } else {
                        float U1 = bm.U1(s0cVar.c + rectF7.left, s0cVar2.c + rectF8.left, f4);
                        float U12 = bm.U1(rectF7.centerY() + s0cVar.d, rectF8.centerY() + s0cVar2.d, f4);
                        float U13 = bm.U1(rectF7.width(), rectF8.width(), f4);
                        RenderNode renderNode = s0cVar2.a[3];
                        float f7 = rectF8.left;
                        float centerY = rectF8.centerY();
                        float width = U13 / rectF8.width();
                        renderNode.setPivotX(0.0f);
                        renderNode.setPivotY(0.0f);
                        renderNode.setScaleX(width);
                        renderNode.setScaleY(width);
                        renderNode.setTranslationX(U1 - (f7 * width));
                        renderNode.setTranslationY(U12 - (centerY * width));
                        renderNode.setAlpha(1.0f);
                        canvas2.drawRenderNode(renderNode);
                    }
                    float f8 = 1.0f - f4;
                    a(canvas, s0cVar.a[5], (f2 * f4) + s0cVar.c, (f6 * f4) + s0cVar.d, f8, 1.0f, 0.0f, 0.0f);
                    a(canvas, s0cVar2.a[5], s0cVar2.c - (f2 * f8), s0cVar2.d - (f6 * f8), f4, 1.0f, 0.0f, 0.0f);
                    RectF rectF9 = rectFArr2[6];
                    RectF rectF10 = rectFArr[6];
                    if (!s0cVar.g || !s0cVar2.g || rectF9.isEmpty() || rectF10.isEmpty()) {
                        a(canvas, s0cVar.a[6], s0cVar.c, s0cVar.d, 1.0f - g(f4, 0.0f, 0.25f), 1.0f, 0.0f, 0.0f);
                        a(canvas, s0cVar2.a[6], s0cVar2.c, s0cVar2.d, g(f4, 0.75f, 1.0f), 1.0f, 0.0f, 0.0f);
                    } else {
                        float f9 = rectF9.right;
                        RectF rectF11 = rectFArr2[c];
                        float f10 = f9 - rectF11.right;
                        float f11 = rectF9.bottom - rectF11.bottom;
                        float f12 = rectF10.right;
                        RectF rectF12 = rectFArr[c];
                        float f13 = f12 - rectF12.right;
                        float f14 = rectF10.bottom - rectF12.bottom;
                        float U14 = bm.U1(f10, f13, f4) + rectF6.right;
                        float U15 = bm.U1(f11, f14, f4) + rectF6.bottom;
                        a(canvas, s0cVar.a[6], U14 - rectF9.right, U15 - rectF9.bottom, f8, 1.0f, 0.0f, 0.0f);
                        a(canvas, s0cVar2.a[6], U14 - rectF10.right, U15 - rectF10.bottom, f4, 1.0f, 0.0f, 0.0f);
                    }
                    i++;
                    canvas3 = canvas;
                    r10 = c;
                }
            }
            c = r10;
            i++;
            canvas3 = canvas;
            r10 = c;
        }
    }

    public final void c(Canvas canvas, RenderNode renderNode, RectF rectF, float f) {
        if (f <= 0.0f || rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
            return;
        }
        RectF rectF2 = this.h;
        if (rectF2.width() <= 0.0f || rectF2.height() <= 0.0f) {
            return;
        }
        float width = rectF2.width() / rectF.width();
        float height = rectF2.height() / rectF.height();
        renderNode.setPivotX(0.0f);
        renderNode.setPivotY(0.0f);
        renderNode.setScaleX(width);
        renderNode.setScaleY(height);
        renderNode.setTranslationX(rectF2.left - (rectF.left * width));
        renderNode.setTranslationY(rectF2.top - (rectF.top * height));
        renderNode.setAlpha(f);
        canvas.drawRenderNode(renderNode);
    }

    public final void d(Canvas canvas, Drawable drawable) {
        float f = this.b;
        u0c u0cVar = this.m;
        int measuredWidth = u0cVar.getMeasuredWidth();
        int measuredHeight = u0cVar.getMeasuredHeight();
        if (this.j == null || !canvas.isHardwareAccelerated()) {
            u0cVar.b(canvas, drawable, (int) ((1.0f - f) * 255.0f));
            return;
        }
        float M = bm.M(28.0f);
        float f2 = measuredHeight;
        double d = f2;
        float f3 = measuredWidth;
        float f4 = c4c.f(M, 2.0f, (float) Math.max(Math.hypot(this.c, d), Math.hypot(f3 - this.c, d)), f);
        this.j.setFloatUniform("center", this.c, f2);
        this.j.setFloatUniform("radius", f4);
        this.j.setFloatUniform("feather", M);
        this.j.setFloatUniform("rim", vxb.I.o() ? 0.04f : 0.08f);
        this.j.setFloatUniform("mode", 0.0f);
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, f3, f2, null);
        u0cVar.b(canvas, drawable, ov7.d4);
        canvas.drawRect(0.0f, 0.0f, f3, f2, this.k);
        canvas.restoreToCount(saveLayer);
        this.j.setFloatUniform("mode", 1.0f);
        canvas.drawRect(0.0f, 0.0f, f3, f2, this.l);
    }
}

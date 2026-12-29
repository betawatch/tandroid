// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.RuntimeShader;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class soe {
    public float b;
    public float c;
    public RuntimeShader j;
    public Paint k;
    public Paint l;
    public Paint p;
    public final /* synthetic */ toe q;
    public final int[] a = {1, 2, 4, 8, 16, 32, 64, 128, 256, 4};
    public final roe[] d = new roe[2];
    public final roe[] e = new roe[2];
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    public final RectF h = new RectF();
    public final RectF i = new RectF();
    private final Path m = new Path();
    private final Path n = new Path();
    public final PathMeasure o = new PathMeasure();

    public soe(toe toeVar) {
        this.q = toeVar;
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

    public static void f(Canvas canvas, RenderNode renderNode, float f, float f2, float f3, float f4, float f5, float f6) {
        if (f6 <= 0.0f) {
            return;
        }
        renderNode.setPivotX(0.0f);
        renderNode.setPivotY(0.0f);
        renderNode.setScaleX(f5);
        renderNode.setScaleY(f5);
        renderNode.setTranslationX(f - (f3 * f5));
        renderNode.setTranslationY(f2 - (f4 * f5));
        renderNode.setAlpha(f6);
        canvas.drawRenderNode(renderNode);
    }

    public static void g(Canvas canvas, roe roeVar, int i, float f, float f2, float f3) {
        float l = l(f3, 0.65f, 1.0f);
        float f4 = 1.0f - f3;
        a(canvas, roeVar.a[i], roeVar.h - (f * f4), roeVar.i - (f2 * f4), l, nm.V1(0.92f, 1.0f, l), roeVar.j, roeVar.k);
    }

    public static void h(Canvas canvas, roe roeVar, int i, float f, float f2, float f3) {
        float l = l(f3, 0.0f, 0.35f);
        a(canvas, roeVar.a[i], (f * f3) + roeVar.h, (f2 * f3) + roeVar.i, 1.0f - l, nm.V1(1.0f, 0.92f, l), roeVar.j, roeVar.k);
    }

    public static void i(RectF rectF, roe roeVar) {
        RectF[] rectFArr = roeVar.b;
        if (rectFArr[2].isEmpty()) {
            return;
        }
        rectF.left -= Math.max(0.0f, rectFArr[2].left - rectFArr[1].left);
    }

    public static void j(float f, RectF rectF, RectF rectF2, RectF rectF3) {
        rectF.set(nm.V1(rectF2.left, rectF3.left, f), nm.V1(rectF2.top, rectF3.top, f), nm.V1(rectF2.right, rectF3.right, f), nm.V1(rectF2.bottom, rectF3.bottom, f));
    }

    public static void k(RectF rectF, roe roeVar, RectF rectF2) {
        RectF[] rectFArr = roeVar.b;
        rectF.set(rectFArr[2]);
        if (!rectFArr[4].isEmpty()) {
            if (rectF.isEmpty()) {
                rectF.set(rectFArr[4]);
            } else {
                rectF.union(rectFArr[4]);
            }
        }
        if (!rectFArr[3].isEmpty()) {
            if (rectF.isEmpty()) {
                rectF.set(rectFArr[3]);
            } else {
                rectF.union(rectFArr[3]);
            }
        }
        if (!rectF.isEmpty()) {
            rectF.offset(roeVar.h, roeVar.i);
        } else {
            rectF.set(rectF2);
            rectF.inset((rectF2.width() / 2.0f) - 1.0f, (rectF2.height() / 2.0f) - 1.0f);
        }
    }

    public static float l(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    public final void b(Canvas canvas, roe roeVar, float f, float f2, float f3) {
        RectF rectF = roeVar.c;
        if (f3 <= 0.0f || rectF.isEmpty()) {
            return;
        }
        if (this.p == null) {
            Paint paint = new Paint(1);
            this.p = paint;
            paint.setStyle(Paint.Style.STROKE);
            this.p.setStrokeCap(Paint.Cap.ROUND);
            this.p.setStrokeJoin(Paint.Join.ROUND);
            this.p.setStrokeWidth(nm.M(2.0f));
        }
        this.p.setColor(yle.q1(Math.min(1.0f, 3.0f * f3), roeVar.d));
        Path path = this.m;
        float f4 = rectF.left;
        float f5 = rectF.top;
        float f6 = rectF.right;
        float f7 = rectF.bottom;
        float[] fArr = pd2.Se;
        float M = nm.M(7.0f);
        path.rewind();
        path.moveTo(f4, f7);
        path.lineTo(f4, f5 + M);
        path.quadTo(f4, f5, M + f4, f5);
        path.lineTo(f6, f5);
        Path path2 = this.m;
        PathMeasure pathMeasure = this.o;
        pathMeasure.setPath(path2, false);
        this.n.rewind();
        pathMeasure.getSegment(0.0f, pathMeasure.getLength() * f3, this.n, true);
        canvas.save();
        canvas.translate(f, f2);
        canvas.drawPath(this.n, this.p);
        canvas.restore();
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

    public final void d(Canvas canvas, roe roeVar, float f, float f2, float f3, float f4, float f5) {
        RectF rectF = roeVar.b[2];
        float f6 = f3 / (roeVar.g - roeVar.f);
        float M = nm.M(1.0f);
        boolean z = roeVar.f - rectF.left > M;
        boolean z2 = rectF.right - roeVar.g > M;
        float f7 = z ? f - M : 0.0f;
        toe toeVar = this.q;
        float width = z2 ? f + f3 + M : toeVar.getWidth();
        canvas.save();
        canvas.clipRect(f7, 0.0f, width, toeVar.getHeight());
        f(canvas, roeVar.a[2], f, f2, roeVar.f, rectF.centerY(), f6, f4);
        canvas.restore();
        if (z || z2) {
            canvas.save();
            canvas.clipOutRect(f7, 0.0f, width, toeVar.getHeight());
            f(canvas, roeVar.a[9], f, f2, roeVar.f, rectF.centerY(), f6, f5);
            canvas.restore();
        }
    }

    public final void e(Canvas canvas, Drawable drawable) {
        float f = this.b;
        toe toeVar = this.q;
        int measuredWidth = toeVar.getMeasuredWidth();
        int measuredHeight = toeVar.getMeasuredHeight();
        if (this.j == null || !canvas.isHardwareAccelerated()) {
            toeVar.b(canvas, drawable, (int) ((1.0f - f) * 255.0f));
            return;
        }
        float M = nm.M(28.0f);
        float f2 = measuredHeight;
        double d = f2;
        float f3 = measuredWidth;
        float A = mob.A(M, 2.0f, (float) Math.max(Math.hypot(this.c, d), Math.hypot(f3 - this.c, d)), f);
        this.j.setFloatUniform("center", this.c, f2);
        this.j.setFloatUniform("radius", A);
        this.j.setFloatUniform("feather", M);
        this.j.setFloatUniform("rim", yle.I.o() ? 0.04f : 0.08f);
        this.j.setFloatUniform("mode", 0.0f);
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, f3, f2, null);
        toeVar.b(canvas, drawable, ex7.d4);
        canvas.drawRect(0.0f, 0.0f, f3, f2, this.k);
        canvas.restoreToCount(saveLayer);
        this.j.setFloatUniform("mode", 1.0f);
        canvas.drawRect(0.0f, 0.0f, f3, f2, this.l);
    }
}

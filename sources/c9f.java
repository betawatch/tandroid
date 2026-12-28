// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class c9f {
    public static final Matrix p = new Matrix();
    private final Path a;
    private final Path b;
    public final Matrix c;
    public Paint d;
    public Paint e;
    public PathMeasure f;
    public final z8f g;
    public float h;
    public float i;
    public float j;
    public float k;
    public int l;
    public String m;
    public Boolean n;
    public final bu o;

    public c9f(c9f c9fVar) {
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = yv7.d4;
        this.m = null;
        this.n = null;
        bu buVar = new bu(0);
        this.o = buVar;
        this.g = new z8f(c9fVar.g, buVar);
        this.a = new Path(c9fVar.a);
        this.b = new Path(c9fVar.b);
        this.h = c9fVar.h;
        this.i = c9fVar.i;
        this.j = c9fVar.j;
        this.k = c9fVar.k;
        this.l = c9fVar.l;
        this.m = c9fVar.m;
        String str = c9fVar.m;
        if (str != null) {
            buVar.put(str, this);
        }
        this.n = c9fVar.n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(z8f z8fVar, Matrix matrix, Canvas canvas, int i, int i2) {
        int i3;
        int i4;
        Matrix matrix2 = z8fVar.a;
        ArrayList arrayList = z8fVar.b;
        matrix2.set(matrix);
        Matrix matrix3 = z8fVar.a;
        matrix3.preConcat(z8fVar.j);
        canvas.save();
        char c = 0;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            a9f a9fVar = (a9f) arrayList.get(i5);
            if (a9fVar instanceof z8f) {
                a((z8f) a9fVar, matrix3, canvas, i, i2);
            } else if (a9fVar instanceof b9f) {
                b9f b9fVar = (b9f) a9fVar;
                float f = i / this.j;
                float f2 = i2 / this.k;
                float min = Math.min(f, f2);
                Matrix matrix4 = this.c;
                matrix4.set(matrix3);
                matrix4.postScale(f, f2);
                float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                matrix3.mapVectors(fArr);
                float hypot = (float) Math.hypot(fArr[c], fArr[1]);
                boolean z = c;
                i3 = i5;
                float hypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                float f3 = (fArr[z ? 1 : 0] * fArr[3]) - (fArr[1] * fArr[2]);
                float max = Math.max(hypot, hypot2);
                float abs = max > 0.0f ? Math.abs(f3) / max : 0.0f;
                if (abs != 0.0f) {
                    Path path = this.a;
                    path.reset();
                    ja8[] ja8VarArr = b9fVar.a;
                    if (ja8VarArr != null) {
                        luh.f(ja8VarArr, path);
                    }
                    Path path2 = this.a;
                    this.b.reset();
                    if (b9fVar instanceof x8f) {
                        this.b.setFillType(b9fVar.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                        this.b.addPath(path2, matrix4);
                        canvas.clipPath(this.b);
                    } else {
                        y8f y8fVar = (y8f) b9fVar;
                        float f4 = y8fVar.i;
                        if (f4 != 0.0f || y8fVar.j != 1.0f) {
                            float f5 = y8fVar.k;
                            float f6 = (f4 + f5) % 1.0f;
                            float f7 = (y8fVar.j + f5) % 1.0f;
                            PathMeasure pathMeasure = this.f;
                            PathMeasure pathMeasure2 = pathMeasure;
                            if (pathMeasure == null) {
                                PathMeasure pathMeasure3 = new PathMeasure();
                                this.f = pathMeasure3;
                                pathMeasure2 = pathMeasure3;
                            }
                            pathMeasure2.setPath(this.a, z);
                            float length = this.f.getLength();
                            float f8 = f6 * length;
                            float f9 = f7 * length;
                            path2.reset();
                            PathMeasure pathMeasure4 = this.f;
                            if (f8 > f9) {
                                pathMeasure4.getSegment(f8, length, path2, true);
                                this.f.getSegment(0.0f, f9, path2, true);
                            } else {
                                pathMeasure4.getSegment(f8, f9, path2, true);
                            }
                            path2.rLineTo(0.0f, 0.0f);
                        }
                        this.b.addPath(path2, matrix4);
                        wq wqVar = y8fVar.f;
                        if (((Shader) wqVar.c) == null && wqVar.b == 0) {
                            i4 = 16777215;
                        } else {
                            if (this.e == null) {
                                Paint paint = new Paint(1);
                                this.e = paint;
                                paint.setStyle(Paint.Style.FILL);
                            }
                            Paint paint2 = this.e;
                            Shader shader = (Shader) wqVar.c;
                            if (shader != null) {
                                shader.setLocalMatrix(matrix4);
                                paint2.setShader(shader);
                                paint2.setAlpha(Math.round(y8fVar.h * 255.0f));
                                i4 = 16777215;
                            } else {
                                paint2.setShader(null);
                                paint2.setAlpha(yv7.d4);
                                int i6 = wqVar.b;
                                float f10 = y8fVar.h;
                                PorterDuff.Mode mode = f9f.w;
                                i4 = 16777215;
                                paint2.setColor((i6 & 16777215) | (((int) (Color.alpha(i6) * f10)) << 24));
                            }
                            paint2.setColorFilter(null);
                            this.b.setFillType(y8fVar.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            canvas.drawPath(this.b, paint2);
                        }
                        wq wqVar2 = y8fVar.d;
                        if (((Shader) wqVar2.c) != null || wqVar2.b != 0) {
                            if (this.d == null) {
                                Paint paint3 = new Paint(1);
                                this.d = paint3;
                                paint3.setStyle(Paint.Style.STROKE);
                            }
                            Paint paint4 = this.d;
                            Paint.Join join = y8fVar.m;
                            if (join != null) {
                                paint4.setStrokeJoin(join);
                            }
                            Paint.Cap cap = y8fVar.l;
                            if (cap != null) {
                                paint4.setStrokeCap(cap);
                            }
                            paint4.setStrokeMiter(y8fVar.n);
                            Shader shader2 = (Shader) wqVar2.c;
                            if (shader2 != null) {
                                shader2.setLocalMatrix(matrix4);
                                paint4.setShader(shader2);
                                paint4.setAlpha(Math.round(y8fVar.g * 255.0f));
                            } else {
                                paint4.setShader(null);
                                paint4.setAlpha(yv7.d4);
                                int i7 = wqVar2.b;
                                float f11 = y8fVar.g;
                                PorterDuff.Mode mode2 = f9f.w;
                                paint4.setColor((i7 & i4) | (((int) (Color.alpha(i7) * f11)) << 24));
                            }
                            paint4.setColorFilter(null);
                            paint4.setStrokeWidth(y8fVar.e * min * abs);
                            canvas.drawPath(this.b, paint4);
                        }
                    }
                }
                i5 = i3 + 1;
                c = 0;
            }
            i3 = i5;
            i5 = i3 + 1;
            c = 0;
        }
        canvas.restore();
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.l;
    }

    public void setAlpha(float f) {
        setRootAlpha((int) (f * 255.0f));
    }

    public void setRootAlpha(int i) {
        this.l = i;
    }

    public c9f() {
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = yv7.d4;
        this.m = null;
        this.n = null;
        this.o = new bu(0);
        this.g = new z8f();
        this.a = new Path();
        this.b = new Path();
    }
}

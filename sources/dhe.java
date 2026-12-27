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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dhe {
    public static final Matrix p = new Matrix();
    private final Path a;
    private final Path b;
    public final Matrix c;
    public Paint d;
    public Paint e;
    public PathMeasure f;
    public final ahe g;
    public float h;
    public float i;
    public float j;
    public float k;
    public int l;
    public String m;
    public Boolean n;
    public final pu o;

    public dhe(dhe dheVar) {
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = q28.d4;
        this.m = null;
        this.n = null;
        pu puVar = new pu(0);
        this.o = puVar;
        this.g = new ahe(dheVar.g, puVar);
        this.a = new Path(dheVar.a);
        this.b = new Path(dheVar.b);
        this.h = dheVar.h;
        this.i = dheVar.i;
        this.j = dheVar.j;
        this.k = dheVar.k;
        this.l = dheVar.l;
        this.m = dheVar.m;
        String str = dheVar.m;
        if (str != null) {
            puVar.put(str, this);
        }
        this.n = dheVar.n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(ahe aheVar, Matrix matrix, Canvas canvas, int i, int i2) {
        int i3;
        int i4;
        Matrix matrix2 = aheVar.a;
        ArrayList arrayList = aheVar.b;
        matrix2.set(matrix);
        Matrix matrix3 = aheVar.a;
        matrix3.preConcat(aheVar.j);
        canvas.save();
        char c = 0;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            bhe bheVar = (bhe) arrayList.get(i5);
            if (bheVar instanceof ahe) {
                a((ahe) bheVar, matrix3, canvas, i, i2);
            } else if (bheVar instanceof che) {
                che cheVar = (che) bheVar;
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
                    hh8[] hh8VarArr = cheVar.a;
                    if (hh8VarArr != null) {
                        y1h.f(hh8VarArr, path);
                    }
                    Path path2 = this.a;
                    this.b.reset();
                    if (cheVar instanceof yge) {
                        this.b.setFillType(cheVar.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                        this.b.addPath(path2, matrix4);
                        canvas.clipPath(this.b);
                    } else {
                        zge zgeVar = (zge) cheVar;
                        float f4 = zgeVar.i;
                        if (f4 != 0.0f || zgeVar.j != 1.0f) {
                            float f5 = zgeVar.k;
                            float f6 = (f4 + f5) % 1.0f;
                            float f7 = (zgeVar.j + f5) % 1.0f;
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
                        jr jrVar = zgeVar.f;
                        if (((Shader) jrVar.c) == null && jrVar.b == 0) {
                            i4 = 16777215;
                        } else {
                            if (this.e == null) {
                                Paint paint = new Paint(1);
                                this.e = paint;
                                paint.setStyle(Paint.Style.FILL);
                            }
                            Paint paint2 = this.e;
                            Shader shader = (Shader) jrVar.c;
                            if (shader != null) {
                                shader.setLocalMatrix(matrix4);
                                paint2.setShader(shader);
                                paint2.setAlpha(Math.round(zgeVar.h * 255.0f));
                                i4 = 16777215;
                            } else {
                                paint2.setShader(null);
                                paint2.setAlpha(q28.d4);
                                int i6 = jrVar.b;
                                float f10 = zgeVar.h;
                                PorterDuff.Mode mode = ghe.w;
                                i4 = 16777215;
                                paint2.setColor((i6 & 16777215) | (((int) (Color.alpha(i6) * f10)) << 24));
                            }
                            paint2.setColorFilter(null);
                            this.b.setFillType(zgeVar.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            canvas.drawPath(this.b, paint2);
                        }
                        jr jrVar2 = zgeVar.d;
                        if (((Shader) jrVar2.c) != null || jrVar2.b != 0) {
                            if (this.d == null) {
                                Paint paint3 = new Paint(1);
                                this.d = paint3;
                                paint3.setStyle(Paint.Style.STROKE);
                            }
                            Paint paint4 = this.d;
                            Paint.Join join = zgeVar.m;
                            if (join != null) {
                                paint4.setStrokeJoin(join);
                            }
                            Paint.Cap cap = zgeVar.l;
                            if (cap != null) {
                                paint4.setStrokeCap(cap);
                            }
                            paint4.setStrokeMiter(zgeVar.n);
                            Shader shader2 = (Shader) jrVar2.c;
                            if (shader2 != null) {
                                shader2.setLocalMatrix(matrix4);
                                paint4.setShader(shader2);
                                paint4.setAlpha(Math.round(zgeVar.g * 255.0f));
                            } else {
                                paint4.setShader(null);
                                paint4.setAlpha(q28.d4);
                                int i7 = jrVar2.b;
                                float f11 = zgeVar.g;
                                PorterDuff.Mode mode2 = ghe.w;
                                paint4.setColor((i7 & i4) | (((int) (Color.alpha(i7) * f11)) << 24));
                            }
                            paint4.setColorFilter(null);
                            paint4.setStrokeWidth(zgeVar.e * min * abs);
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

    public dhe() {
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = q28.d4;
        this.m = null;
        this.n = null;
        this.o = new pu(0);
        this.g = new ahe();
        this.a = new Path();
        this.b = new Path();
    }
}

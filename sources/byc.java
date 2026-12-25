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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class byc {
    public static final Matrix p = new Matrix();
    private final Path a;
    private final Path b;
    public final Matrix c;
    public Paint d;
    public Paint e;
    public PathMeasure f;
    public final yxc g;
    public float h;
    public float i;
    public float j;
    public float k;
    public int l;
    public String m;
    public Boolean n;
    public final ru o;

    public byc(byc bycVar) {
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = v28.d4;
        this.m = null;
        this.n = null;
        ru ruVar = new ru(0);
        this.o = ruVar;
        this.g = new yxc(bycVar.g, ruVar);
        this.a = new Path(bycVar.a);
        this.b = new Path(bycVar.b);
        this.h = bycVar.h;
        this.i = bycVar.i;
        this.j = bycVar.j;
        this.k = bycVar.k;
        this.l = bycVar.l;
        this.m = bycVar.m;
        String str = bycVar.m;
        if (str != null) {
            ruVar.put(str, this);
        }
        this.n = bycVar.n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(yxc yxcVar, Matrix matrix, Canvas canvas, int i, int i2) {
        int i3;
        int i4;
        Matrix matrix2 = yxcVar.a;
        ArrayList arrayList = yxcVar.b;
        matrix2.set(matrix);
        Matrix matrix3 = yxcVar.a;
        matrix3.preConcat(yxcVar.j);
        canvas.save();
        char c = 0;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            zxc zxcVar = (zxc) arrayList.get(i5);
            if (zxcVar instanceof yxc) {
                a((yxc) zxcVar, matrix3, canvas, i, i2);
            } else if (zxcVar instanceof ayc) {
                ayc aycVar = (ayc) zxcVar;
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
                    mh8[] mh8VarArr = aycVar.a;
                    if (mh8VarArr != null) {
                        xif.f(mh8VarArr, path);
                    }
                    Path path2 = this.a;
                    this.b.reset();
                    if (aycVar instanceof wxc) {
                        this.b.setFillType(aycVar.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                        this.b.addPath(path2, matrix4);
                        canvas.clipPath(this.b);
                    } else {
                        xxc xxcVar = (xxc) aycVar;
                        float f4 = xxcVar.i;
                        if (f4 != 0.0f || xxcVar.j != 1.0f) {
                            float f5 = xxcVar.k;
                            float f6 = (f4 + f5) % 1.0f;
                            float f7 = (xxcVar.j + f5) % 1.0f;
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
                        lr lrVar = xxcVar.f;
                        if (((Shader) lrVar.c) == null && lrVar.b == 0) {
                            i4 = 16777215;
                        } else {
                            if (this.e == null) {
                                Paint paint = new Paint(1);
                                this.e = paint;
                                paint.setStyle(Paint.Style.FILL);
                            }
                            Paint paint2 = this.e;
                            Shader shader = (Shader) lrVar.c;
                            if (shader != null) {
                                shader.setLocalMatrix(matrix4);
                                paint2.setShader(shader);
                                paint2.setAlpha(Math.round(xxcVar.h * 255.0f));
                                i4 = 16777215;
                            } else {
                                paint2.setShader(null);
                                paint2.setAlpha(v28.d4);
                                int i6 = lrVar.b;
                                float f10 = xxcVar.h;
                                PorterDuff.Mode mode = eyc.w;
                                i4 = 16777215;
                                paint2.setColor((i6 & 16777215) | (((int) (Color.alpha(i6) * f10)) << 24));
                            }
                            paint2.setColorFilter(null);
                            this.b.setFillType(xxcVar.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            canvas.drawPath(this.b, paint2);
                        }
                        lr lrVar2 = xxcVar.d;
                        if (((Shader) lrVar2.c) != null || lrVar2.b != 0) {
                            if (this.d == null) {
                                Paint paint3 = new Paint(1);
                                this.d = paint3;
                                paint3.setStyle(Paint.Style.STROKE);
                            }
                            Paint paint4 = this.d;
                            Paint.Join join = xxcVar.m;
                            if (join != null) {
                                paint4.setStrokeJoin(join);
                            }
                            Paint.Cap cap = xxcVar.l;
                            if (cap != null) {
                                paint4.setStrokeCap(cap);
                            }
                            paint4.setStrokeMiter(xxcVar.n);
                            Shader shader2 = (Shader) lrVar2.c;
                            if (shader2 != null) {
                                shader2.setLocalMatrix(matrix4);
                                paint4.setShader(shader2);
                                paint4.setAlpha(Math.round(xxcVar.g * 255.0f));
                            } else {
                                paint4.setShader(null);
                                paint4.setAlpha(v28.d4);
                                int i7 = lrVar2.b;
                                float f11 = xxcVar.g;
                                PorterDuff.Mode mode2 = eyc.w;
                                paint4.setColor((i7 & i4) | (((int) (Color.alpha(i7) * f11)) << 24));
                            }
                            paint4.setColorFilter(null);
                            paint4.setStrokeWidth(xxcVar.e * min * abs);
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

    public byc() {
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = v28.d4;
        this.m = null;
        this.n = null;
        this.o = new ru(0);
        this.g = new yxc();
        this.a = new Path();
        this.b = new Path();
    }
}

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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class nhc {
    public static final Matrix p = new Matrix();
    private final Path a;
    private final Path b;
    public final Matrix c;
    public Paint d;
    public Paint e;
    public PathMeasure f;
    public final khc g;
    public float h;
    public float i;
    public float j;
    public float k;
    public int l;
    public String m;
    public Boolean n;
    public final ps o;

    public nhc(nhc nhcVar) {
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = lq7.d4;
        this.m = null;
        this.n = null;
        ps psVar = new ps(0);
        this.o = psVar;
        this.g = new khc(nhcVar.g, psVar);
        this.a = new Path(nhcVar.a);
        this.b = new Path(nhcVar.b);
        this.h = nhcVar.h;
        this.i = nhcVar.i;
        this.j = nhcVar.j;
        this.k = nhcVar.k;
        this.l = nhcVar.l;
        this.m = nhcVar.m;
        String str = nhcVar.m;
        if (str != null) {
            psVar.put(str, this);
        }
        this.n = nhcVar.n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(khc khcVar, Matrix matrix, Canvas canvas, int i, int i2) {
        int i3;
        int i4;
        Matrix matrix2 = khcVar.a;
        ArrayList arrayList = khcVar.b;
        matrix2.set(matrix);
        Matrix matrix3 = khcVar.a;
        matrix3.preConcat(khcVar.j);
        canvas.save();
        char c = 0;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            lhc lhcVar = (lhc) arrayList.get(i5);
            if (lhcVar instanceof khc) {
                a((khc) lhcVar, matrix3, canvas, i, i2);
            } else if (lhcVar instanceof mhc) {
                mhc mhcVar = (mhc) lhcVar;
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
                    v48[] v48VarArr = mhcVar.a;
                    if (v48VarArr != null) {
                        zze.f(v48VarArr, path);
                    }
                    Path path2 = this.a;
                    this.b.reset();
                    if (mhcVar instanceof ihc) {
                        this.b.setFillType(mhcVar.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                        this.b.addPath(path2, matrix4);
                        canvas.clipPath(this.b);
                    } else {
                        jhc jhcVar = (jhc) mhcVar;
                        float f4 = jhcVar.i;
                        if (f4 != 0.0f || jhcVar.j != 1.0f) {
                            float f5 = jhcVar.k;
                            float f6 = (f4 + f5) % 1.0f;
                            float f7 = (jhcVar.j + f5) % 1.0f;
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
                        kp kpVar = jhcVar.f;
                        if (((Shader) kpVar.c) == null && kpVar.b == 0) {
                            i4 = 16777215;
                        } else {
                            if (this.e == null) {
                                Paint paint = new Paint(1);
                                this.e = paint;
                                paint.setStyle(Paint.Style.FILL);
                            }
                            Paint paint2 = this.e;
                            Shader shader = (Shader) kpVar.c;
                            if (shader != null) {
                                shader.setLocalMatrix(matrix4);
                                paint2.setShader(shader);
                                paint2.setAlpha(Math.round(jhcVar.h * 255.0f));
                                i4 = 16777215;
                            } else {
                                paint2.setShader(null);
                                paint2.setAlpha(lq7.d4);
                                int i6 = kpVar.b;
                                float f10 = jhcVar.h;
                                PorterDuff.Mode mode = qhc.w;
                                i4 = 16777215;
                                paint2.setColor((i6 & 16777215) | (((int) (Color.alpha(i6) * f10)) << 24));
                            }
                            paint2.setColorFilter(null);
                            this.b.setFillType(jhcVar.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            canvas.drawPath(this.b, paint2);
                        }
                        kp kpVar2 = jhcVar.d;
                        if (((Shader) kpVar2.c) != null || kpVar2.b != 0) {
                            if (this.d == null) {
                                Paint paint3 = new Paint(1);
                                this.d = paint3;
                                paint3.setStyle(Paint.Style.STROKE);
                            }
                            Paint paint4 = this.d;
                            Paint.Join join = jhcVar.m;
                            if (join != null) {
                                paint4.setStrokeJoin(join);
                            }
                            Paint.Cap cap = jhcVar.l;
                            if (cap != null) {
                                paint4.setStrokeCap(cap);
                            }
                            paint4.setStrokeMiter(jhcVar.n);
                            Shader shader2 = (Shader) kpVar2.c;
                            if (shader2 != null) {
                                shader2.setLocalMatrix(matrix4);
                                paint4.setShader(shader2);
                                paint4.setAlpha(Math.round(jhcVar.g * 255.0f));
                            } else {
                                paint4.setShader(null);
                                paint4.setAlpha(lq7.d4);
                                int i7 = kpVar2.b;
                                float f11 = jhcVar.g;
                                PorterDuff.Mode mode2 = qhc.w;
                                paint4.setColor((i7 & i4) | (((int) (Color.alpha(i7) * f11)) << 24));
                            }
                            paint4.setColorFilter(null);
                            paint4.setStrokeWidth(jhcVar.e * min * abs);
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

    public nhc() {
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = lq7.d4;
        this.m = null;
        this.n = null;
        this.o = new ps(0);
        this.g = new khc();
        this.a = new Path();
        this.b = new Path();
    }
}

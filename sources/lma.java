// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lma {
    public pj9 a;
    public jj9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public cma h;
    public float i;
    public float j;
    public kma k;
    public hma l;
    public ArrayList m;
    public ArrayList n;
    public Matrix o;
    public float[] p;

    public static float a(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = f5 - f3;
        float f8 = f6 - f4;
        float max = Math.max(Math.min((((f2 - f4) * f8) + ((f - f3) * f7)) / ((f8 * f8) + (f7 * f7)), 1.0f), 0.0f);
        float f9 = ((f7 * max) + f3) - f;
        float f10 = ((max * f8) + f4) - f2;
        return (float) Math.sqrt((f10 * f10) + (f9 * f9));
    }

    public final void b(Canvas canvas, iwa iwaVar, kma kmaVar) {
        float width = (kmaVar.d / iwaVar.a) * canvas.getWidth();
        float height = (kmaVar.e / iwaVar.b) * canvas.getHeight();
        float M = bm.M(5.0f);
        boolean z = kmaVar.a;
        canvas.drawCircle(width, height, M, z ? this.d : this.f);
        canvas.drawCircle((kmaVar.d / iwaVar.a) * canvas.getWidth(), (kmaVar.e / iwaVar.b) * canvas.getHeight(), bm.M(5.0f), z ? this.e : this.g);
    }

    public final void c(float f, float f2, boolean z) {
        float[] fArr = this.p;
        fArr[0] = f;
        fArr[1] = f2;
        d(z);
    }

    public final void d(boolean z) {
        float[] fArr = this.p;
        cma cmaVar = this.h;
        if (cmaVar != null) {
            float f = cmaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - cmaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - cmaVar.c;
                double d = f * (z ? -1 : 1);
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                float d2 = (float) dt8.d(d, fArr[1], Math.sin(d) * fArr[0]);
                cma cmaVar2 = this.h;
                fArr[0] = cos + cmaVar2.b;
                fArr[1] = d2 + cmaVar2.c;
            }
        }
    }

    public final void e() {
        cma cmaVar;
        pj9 pj9Var = this.a;
        if (pj9Var == null || pj9Var.getPainting() == null || (cmaVar = this.h) == null) {
            return;
        }
        cmaVar.f = pj9Var.getCurrentWeight();
        c68 painting = pj9Var.getPainting();
        cma cmaVar2 = this.h;
        int currentColor = pj9Var.getCurrentColor();
        if (cmaVar2 == null) {
            painting.getClass();
        } else if (painting.r != null) {
            painting.f.f(new wc5((Object) painting, (Object) cmaVar2, currentColor, (byte) 25));
        }
        this.m.clear();
        this.n.clear();
        this.h = null;
        oj9 oj9Var = pj9Var.a;
        if (oj9Var != null) {
            oj9Var.w();
        }
        pj9Var.e.z = true;
    }
}

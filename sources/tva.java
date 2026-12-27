// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tva {
    public zr9 a;
    public tr9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public kva h;
    public float i;
    public float j;
    public sva k;
    public pva l;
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

    public final void b(Canvas canvas, v5b v5bVar, sva svaVar) {
        float width = (svaVar.d / v5bVar.a) * canvas.getWidth();
        float height = (svaVar.e / v5bVar.b) * canvas.getHeight();
        float M = an.M(5.0f);
        boolean z = svaVar.a;
        canvas.drawCircle(width, height, M, z ? this.d : this.f);
        canvas.drawCircle((svaVar.d / v5bVar.a) * canvas.getWidth(), (svaVar.e / v5bVar.b) * canvas.getHeight(), an.M(5.0f), z ? this.e : this.g);
    }

    public final void c(float f, float f2, boolean z) {
        float[] fArr = this.p;
        fArr[0] = f;
        fArr[1] = f2;
        d(z);
    }

    public final void d(boolean z) {
        float[] fArr = this.p;
        kva kvaVar = this.h;
        if (kvaVar != null) {
            float f = kvaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - kvaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - kvaVar.c;
                double d = f * (z ? -1 : 1);
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                float d2 = (float) g19.d(d, fArr[1], Math.sin(d) * fArr[0]);
                kva kvaVar2 = this.h;
                fArr[0] = cos + kvaVar2.b;
                fArr[1] = d2 + kvaVar2.c;
            }
        }
    }

    public final void e() {
        kva kvaVar;
        zr9 zr9Var = this.a;
        if (zr9Var == null || zr9Var.getPainting() == null || (kvaVar = this.h) == null) {
            return;
        }
        kvaVar.f = zr9Var.getCurrentWeight();
        ce8 painting = zr9Var.getPainting();
        kva kvaVar2 = this.h;
        int currentColor = zr9Var.getCurrentColor();
        if (kvaVar2 == null) {
            painting.getClass();
        } else if (painting.r != null) {
            painting.f.f(new pf5((Object) painting, (Object) kvaVar2, currentColor, (byte) 24));
        }
        this.m.clear();
        this.n.clear();
        this.h = null;
        yr9 yr9Var = zr9Var.a;
        if (yr9Var != null) {
            yr9Var.J();
        }
        zr9Var.e.z = true;
    }
}

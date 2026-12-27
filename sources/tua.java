// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tua {
    public ar9 a;
    public uq9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public kua h;
    public float i;
    public float j;
    public sua k;
    public pua l;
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

    public final void b(Canvas canvas, w4b w4bVar, sua suaVar) {
        float width = (suaVar.d / w4bVar.a) * canvas.getWidth();
        float height = (suaVar.e / w4bVar.b) * canvas.getHeight();
        float M = an.M(5.0f);
        boolean z = suaVar.a;
        canvas.drawCircle(width, height, M, z ? this.d : this.f);
        canvas.drawCircle((suaVar.d / w4bVar.a) * canvas.getWidth(), (suaVar.e / w4bVar.b) * canvas.getHeight(), an.M(5.0f), z ? this.e : this.g);
    }

    public final void c(float f, float f2, boolean z) {
        float[] fArr = this.p;
        fArr[0] = f;
        fArr[1] = f2;
        d(z);
    }

    public final void d(boolean z) {
        float[] fArr = this.p;
        kua kuaVar = this.h;
        if (kuaVar != null) {
            float f = kuaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - kuaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - kuaVar.c;
                double d = f * (z ? -1 : 1);
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                float d2 = (float) g09.d(d, fArr[1], Math.sin(d) * fArr[0]);
                kua kuaVar2 = this.h;
                fArr[0] = cos + kuaVar2.b;
                fArr[1] = d2 + kuaVar2.c;
            }
        }
    }

    public final void e() {
        kua kuaVar;
        ar9 ar9Var = this.a;
        if (ar9Var == null || ar9Var.getPainting() == null || (kuaVar = this.h) == null) {
            return;
        }
        kuaVar.f = ar9Var.getCurrentWeight();
        cd8 painting = ar9Var.getPainting();
        kua kuaVar2 = this.h;
        int currentColor = ar9Var.getCurrentColor();
        if (kuaVar2 == null) {
            painting.getClass();
        } else if (painting.r != null) {
            painting.f.f(new nf5((Object) painting, (Object) kuaVar2, currentColor, (byte) 24));
        }
        this.m.clear();
        this.n.clear();
        this.h = null;
        zq9 zq9Var = ar9Var.a;
        if (zq9Var != null) {
            zq9Var.J();
        }
        ar9Var.e.z = true;
    }
}

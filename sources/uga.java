// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uga {
    public cf9 a;
    public we9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public kga h;
    public float i;
    public float j;
    public tga k;
    public qga l;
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

    public final void b(Canvas canvas, xpa xpaVar, tga tgaVar) {
        float width = (tgaVar.d / xpaVar.a) * canvas.getWidth();
        float height = (tgaVar.e / xpaVar.b) * canvas.getHeight();
        float M = pm.M(5.0f);
        boolean z = tgaVar.a;
        canvas.drawCircle(width, height, M, z ? this.d : this.f);
        canvas.drawCircle((tgaVar.d / xpaVar.a) * canvas.getWidth(), (tgaVar.e / xpaVar.b) * canvas.getHeight(), pm.M(5.0f), z ? this.e : this.g);
    }

    public final void c(float f, float f2, boolean z) {
        float[] fArr = this.p;
        fArr[0] = f;
        fArr[1] = f2;
        d(z);
    }

    public final void d(boolean z) {
        float[] fArr = this.p;
        kga kgaVar = this.h;
        if (kgaVar != null) {
            float f = kgaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - kgaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - kgaVar.c;
                double d = f * (z ? -1 : 1);
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                float d2 = (float) qp8.d(d, fArr[1], Math.sin(d) * fArr[0]);
                kga kgaVar2 = this.h;
                fArr[0] = cos + kgaVar2.b;
                fArr[1] = d2 + kgaVar2.c;
            }
        }
    }

    public final void e() {
        kga kgaVar;
        cf9 cf9Var = this.a;
        if (cf9Var == null || cf9Var.getPainting() == null || (kgaVar = this.h) == null) {
            return;
        }
        kgaVar.f = cf9Var.getCurrentWeight();
        q38 painting = cf9Var.getPainting();
        kga kgaVar2 = this.h;
        int currentColor = cf9Var.getCurrentColor();
        if (kgaVar2 == null) {
            painting.getClass();
        } else if (painting.r != null) {
            painting.f.f(new t85((Object) painting, (Object) kgaVar2, currentColor, (byte) 24));
        }
        this.m.clear();
        this.n.clear();
        this.h = null;
        bf9 bf9Var = cf9Var.a;
        if (bf9Var != null) {
            bf9Var.L();
        }
        cf9Var.e.z = true;
    }
}

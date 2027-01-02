// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gca {
    public jb9 a;
    public db9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public wba h;
    public float i;
    public float j;
    public fca k;
    public cca l;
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

    public final void b(Canvas canvas, ala alaVar, fca fcaVar) {
        float width = (fcaVar.d / alaVar.a) * canvas.getWidth();
        float height = (fcaVar.e / alaVar.b) * canvas.getHeight();
        float M = pm.M(5.0f);
        boolean z = fcaVar.a;
        canvas.drawCircle(width, height, M, z ? this.d : this.f);
        canvas.drawCircle((fcaVar.d / alaVar.a) * canvas.getWidth(), (fcaVar.e / alaVar.b) * canvas.getHeight(), pm.M(5.0f), z ? this.e : this.g);
    }

    public final void c(float f, float f2, boolean z) {
        float[] fArr = this.p;
        fArr[0] = f;
        fArr[1] = f2;
        d(z);
    }

    public final void d(boolean z) {
        float[] fArr = this.p;
        wba wbaVar = this.h;
        if (wbaVar != null) {
            float f = wbaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - wbaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - wbaVar.c;
                double d = f * (z ? -1 : 1);
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                float d2 = (float) qm8.d(d, fArr[1], Math.sin(d) * fArr[0]);
                wba wbaVar2 = this.h;
                fArr[0] = cos + wbaVar2.b;
                fArr[1] = d2 + wbaVar2.c;
            }
        }
    }

    public final void e() {
        wba wbaVar;
        jb9 jb9Var = this.a;
        if (jb9Var == null || jb9Var.getPainting() == null || (wbaVar = this.h) == null) {
            return;
        }
        wbaVar.f = jb9Var.getCurrentWeight();
        a18 painting = jb9Var.getPainting();
        wba wbaVar2 = this.h;
        int currentColor = jb9Var.getCurrentColor();
        if (wbaVar2 == null) {
            painting.getClass();
        } else if (painting.r != null) {
            painting.f.f(new x65((Object) painting, (Object) wbaVar2, currentColor, (byte) 24));
        }
        this.m.clear();
        this.n.clear();
        this.h = null;
        ib9 ib9Var = jb9Var.a;
        if (ib9Var != null) {
            ib9Var.V();
        }
        jb9Var.e.z = true;
    }
}

// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ela {
    public si9 a;
    public mi9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public uka h;
    public float i;
    public float j;
    public dla k;
    public ala l;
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

    public final void b(Canvas canvas, cva cvaVar, dla dlaVar) {
        float width = (dlaVar.d / cvaVar.a) * canvas.getWidth();
        float height = (dlaVar.e / cvaVar.b) * canvas.getHeight();
        float M = bm.M(5.0f);
        boolean z = dlaVar.a;
        canvas.drawCircle(width, height, M, z ? this.d : this.f);
        canvas.drawCircle((dlaVar.d / cvaVar.a) * canvas.getWidth(), (dlaVar.e / cvaVar.b) * canvas.getHeight(), bm.M(5.0f), z ? this.e : this.g);
    }

    public final void c(float f, float f2, boolean z) {
        float[] fArr = this.p;
        fArr[0] = f;
        fArr[1] = f2;
        d(z);
    }

    public final void d(boolean z) {
        float[] fArr = this.p;
        uka ukaVar = this.h;
        if (ukaVar != null) {
            float f = ukaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - ukaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - ukaVar.c;
                double d = f * (z ? -1 : 1);
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                float d2 = (float) js8.d(d, fArr[1], Math.sin(d) * fArr[0]);
                uka ukaVar2 = this.h;
                fArr[0] = cos + ukaVar2.b;
                fArr[1] = d2 + ukaVar2.c;
            }
        }
    }

    public final void e() {
        uka ukaVar;
        si9 si9Var = this.a;
        if (si9Var == null || si9Var.getPainting() == null || (ukaVar = this.h) == null) {
            return;
        }
        ukaVar.f = si9Var.getCurrentWeight();
        i58 painting = si9Var.getPainting();
        uka ukaVar2 = this.h;
        int currentColor = si9Var.getCurrentColor();
        if (ukaVar2 == null) {
            painting.getClass();
        } else if (painting.r != null) {
            painting.f.f(new yb5((Object) painting, (Object) ukaVar2, currentColor, (byte) 24));
        }
        this.m.clear();
        this.n.clear();
        this.h = null;
        ri9 ri9Var = si9Var.a;
        if (ri9Var != null) {
            ri9Var.u();
        }
        si9Var.e.z = true;
    }
}

// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hma {
    public lj9 a;
    public fj9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public yla h;
    public float i;
    public float j;
    public gma k;
    public dma l;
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

    public final void b(Canvas canvas, ewa ewaVar, gma gmaVar) {
        float width = (gmaVar.d / ewaVar.a) * canvas.getWidth();
        float height = (gmaVar.e / ewaVar.b) * canvas.getHeight();
        float M = bm.M(5.0f);
        boolean z = gmaVar.a;
        canvas.drawCircle(width, height, M, z ? this.d : this.f);
        canvas.drawCircle((gmaVar.d / ewaVar.a) * canvas.getWidth(), (gmaVar.e / ewaVar.b) * canvas.getHeight(), bm.M(5.0f), z ? this.e : this.g);
    }

    public final void c(float f, float f2, boolean z) {
        float[] fArr = this.p;
        fArr[0] = f;
        fArr[1] = f2;
        d(z);
    }

    public final void d(boolean z) {
        float[] fArr = this.p;
        yla ylaVar = this.h;
        if (ylaVar != null) {
            float f = ylaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - ylaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - ylaVar.c;
                double d = f * (z ? -1 : 1);
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                float d2 = (float) zs8.d(d, fArr[1], Math.sin(d) * fArr[0]);
                yla ylaVar2 = this.h;
                fArr[0] = cos + ylaVar2.b;
                fArr[1] = d2 + ylaVar2.c;
            }
        }
    }

    public final void e() {
        yla ylaVar;
        lj9 lj9Var = this.a;
        if (lj9Var == null || lj9Var.getPainting() == null || (ylaVar = this.h) == null) {
            return;
        }
        ylaVar.f = lj9Var.getCurrentWeight();
        y58 painting = lj9Var.getPainting();
        yla ylaVar2 = this.h;
        int currentColor = lj9Var.getCurrentColor();
        if (ylaVar2 == null) {
            painting.getClass();
        } else if (painting.r != null) {
            painting.f.f(new tc5((Object) painting, (Object) ylaVar2, currentColor, (byte) 24));
        }
        this.m.clear();
        this.n.clear();
        this.h = null;
        kj9 kj9Var = lj9Var.a;
        if (kj9Var != null) {
            kj9Var.w();
        }
        lj9Var.e.z = true;
    }
}

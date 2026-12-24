// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bwa {
    public fs9 a;
    public zr9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public sva h;
    public float i;
    public float j;
    public awa k;
    public xva l;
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

    public final void b(Canvas canvas, c6b c6bVar, awa awaVar) {
        float width = (awaVar.d / c6bVar.a) * canvas.getWidth();
        float height = (awaVar.e / c6bVar.b) * canvas.getHeight();
        float M = cn.M(5.0f);
        boolean z = awaVar.a;
        canvas.drawCircle(width, height, M, z ? this.d : this.f);
        canvas.drawCircle((awaVar.d / c6bVar.a) * canvas.getWidth(), (awaVar.e / c6bVar.b) * canvas.getHeight(), cn.M(5.0f), z ? this.e : this.g);
    }

    public final void c(float f, float f2, boolean z) {
        float[] fArr = this.p;
        fArr[0] = f;
        fArr[1] = f2;
        d(z);
    }

    public final void d(boolean z) {
        float[] fArr = this.p;
        sva svaVar = this.h;
        if (svaVar != null) {
            float f = svaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - svaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - svaVar.c;
                double d = f * (z ? -1 : 1);
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                float d2 = (float) j19.d(d, fArr[1], Math.sin(d) * fArr[0]);
                sva svaVar2 = this.h;
                fArr[0] = cos + svaVar2.b;
                fArr[1] = d2 + svaVar2.c;
            }
        }
    }

    public final void e() {
        sva svaVar;
        fs9 fs9Var = this.a;
        if (fs9Var == null || fs9Var.getPainting() == null || (svaVar = this.h) == null) {
            return;
        }
        svaVar.f = fs9Var.getCurrentWeight();
        he8 painting = fs9Var.getPainting();
        sva svaVar2 = this.h;
        int currentColor = fs9Var.getCurrentColor();
        if (svaVar2 == null) {
            painting.getClass();
        } else if (painting.r != null) {
            painting.f.f(new xf5((Object) painting, (Object) svaVar2, currentColor, (byte) 24));
        }
        this.m.clear();
        this.n.clear();
        this.h = null;
        es9 es9Var = fs9Var.a;
        if (es9Var != null) {
            es9Var.E();
        }
        fs9Var.e.z = true;
    }
}

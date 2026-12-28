// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jla {
    public ui9 a;
    public oi9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public ala h;
    public float i;
    public float j;
    public ila k;
    public fla l;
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

    public final void b(Canvas canvas, uua uuaVar, ila ilaVar) {
        float width = (ilaVar.d / uuaVar.a) * canvas.getWidth();
        float height = (ilaVar.e / uuaVar.b) * canvas.getHeight();
        float M = nm.M(5.0f);
        boolean z = ilaVar.a;
        canvas.drawCircle(width, height, M, z ? this.d : this.f);
        canvas.drawCircle((ilaVar.d / uuaVar.a) * canvas.getWidth(), (ilaVar.e / uuaVar.b) * canvas.getHeight(), nm.M(5.0f), z ? this.e : this.g);
    }

    public final void c(float f, float f2, boolean z) {
        float[] fArr = this.p;
        fArr[0] = f;
        fArr[1] = f2;
        d(z);
    }

    public final void d(boolean z) {
        float[] fArr = this.p;
        ala alaVar = this.h;
        if (alaVar != null) {
            float f = alaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - alaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - alaVar.c;
                double d = f * (z ? -1 : 1);
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                float d2 = (float) vs8.d(d, fArr[1], Math.sin(d) * fArr[0]);
                ala alaVar2 = this.h;
                fArr[0] = cos + alaVar2.b;
                fArr[1] = d2 + alaVar2.c;
            }
        }
    }

    public final void e() {
        ala alaVar;
        ui9 ui9Var = this.a;
        if (ui9Var == null || ui9Var.getPainting() == null || (alaVar = this.h) == null) {
            return;
        }
        alaVar.f = ui9Var.getCurrentWeight();
        i68 painting = ui9Var.getPainting();
        ala alaVar2 = this.h;
        int currentColor = ui9Var.getCurrentColor();
        if (alaVar2 == null) {
            painting.getClass();
        } else if (painting.r != null) {
            painting.f.f(new lb5((Object) painting, (Object) alaVar2, currentColor, (byte) 24));
        }
        this.m.clear();
        this.n.clear();
        this.h = null;
        ti9 ti9Var = ui9Var.a;
        if (ti9Var != null) {
            ti9Var.G();
        }
        ui9Var.e.z = true;
    }
}

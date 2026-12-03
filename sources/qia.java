// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class qia {
    public zf9 a;
    public tf9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public hia h;
    public float i;
    public float j;
    public pia k;
    public mia l;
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

    public final void b(Canvas canvas, gsa gsaVar, pia piaVar) {
        float width = (piaVar.d / gsaVar.a) * canvas.getWidth();
        float height = (piaVar.e / gsaVar.b) * canvas.getHeight();
        float M = pl.M(5.0f);
        boolean z = piaVar.a;
        canvas.drawCircle(width, height, M, z ? this.d : this.f);
        canvas.drawCircle((piaVar.d / gsaVar.a) * canvas.getWidth(), (piaVar.e / gsaVar.b) * canvas.getHeight(), pl.M(5.0f), z ? this.e : this.g);
    }

    public final void c(float f, float f2, boolean z) {
        float[] fArr = this.p;
        fArr[0] = f;
        fArr[1] = f2;
        d(z);
    }

    public final void d(boolean z) {
        float[] fArr = this.p;
        hia hiaVar = this.h;
        if (hiaVar != null) {
            float f = hiaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - hiaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - hiaVar.c;
                double d = f * (z ? -1 : 1);
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                float d2 = (float) op8.d(d, fArr[1], Math.sin(d) * fArr[0]);
                hia hiaVar2 = this.h;
                fArr[0] = cos + hiaVar2.b;
                fArr[1] = d2 + hiaVar2.c;
            }
        }
    }

    public final void e() {
        hia hiaVar;
        zf9 zf9Var = this.a;
        if (zf9Var == null || zf9Var.getPainting() == null || (hiaVar = this.h) == null) {
            return;
        }
        hiaVar.f = zf9Var.getCurrentWeight();
        m28 painting = zf9Var.getPainting();
        hia hiaVar2 = this.h;
        int currentColor = zf9Var.getCurrentColor();
        if (hiaVar2 == null) {
            painting.getClass();
        } else if (painting.r != null) {
            painting.f.f(new fa5((Object) painting, (Object) hiaVar2, currentColor, (byte) 22));
        }
        this.m.clear();
        this.n.clear();
        this.h = null;
        yf9 yf9Var = zf9Var.a;
        if (yf9Var != null) {
            yf9Var.v();
        }
        zf9Var.e.z = true;
    }
}

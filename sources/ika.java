// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ika {
    public ph9 a;
    public jh9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public zja h;
    public float i;
    public float j;
    public hka k;
    public eka l;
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

    public final void b(Canvas canvas, fua fuaVar, hka hkaVar) {
        float width = (hkaVar.d / fuaVar.a) * canvas.getWidth();
        float height = (hkaVar.e / fuaVar.b) * canvas.getHeight();
        float M = ul.M(5.0f);
        boolean z = hkaVar.a;
        canvas.drawCircle(width, height, M, z ? this.d : this.f);
        canvas.drawCircle((hkaVar.d / fuaVar.a) * canvas.getWidth(), (hkaVar.e / fuaVar.b) * canvas.getHeight(), ul.M(5.0f), z ? this.e : this.g);
    }

    public final void c(float f, float f2, boolean z) {
        float[] fArr = this.p;
        fArr[0] = f;
        fArr[1] = f2;
        d(z);
    }

    public final void d(boolean z) {
        float[] fArr = this.p;
        zja zjaVar = this.h;
        if (zjaVar != null) {
            float f = zjaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - zjaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - zjaVar.c;
                double d = f * (z ? -1 : 1);
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                float d2 = (float) er8.d(d, fArr[1], Math.sin(d) * fArr[0]);
                zja zjaVar2 = this.h;
                fArr[0] = cos + zjaVar2.b;
                fArr[1] = d2 + zjaVar2.c;
            }
        }
    }

    public final void e() {
        zja zjaVar;
        ph9 ph9Var = this.a;
        if (ph9Var == null || ph9Var.getPainting() == null || (zjaVar = this.h) == null) {
            return;
        }
        zjaVar.f = ph9Var.getCurrentWeight();
        a48 painting = ph9Var.getPainting();
        zja zjaVar2 = this.h;
        int currentColor = ph9Var.getCurrentColor();
        if (zjaVar2 == null) {
            painting.getClass();
        } else if (painting.r != null) {
            painting.f.f(new ta5((Object) painting, (Object) zjaVar2, currentColor, (byte) 22));
        }
        this.m.clear();
        this.n.clear();
        this.h = null;
        oh9 oh9Var = ph9Var.a;
        if (oh9Var != null) {
            oh9Var.t();
        }
        ph9Var.e.z = true;
    }
}

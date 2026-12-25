// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class igd {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final /* synthetic */ jgd h;

    public igd(jgd jgdVar, igd igdVar, float f, boolean z) {
        float z2;
        this.h = jgdVar;
        this.f = z;
        this.b = f;
        this.a = igdVar != null ? igdVar.a : f;
        this.g = (igdVar == null || z) ? SystemClock.uptimeMillis() : igdVar.g;
        float f2 = 0.0f;
        float a = (igdVar == null || !z) ? 0.0f : igdVar.a();
        if (igdVar != null) {
            float f3 = igdVar.c;
            f2 = pl4.z(1.0f, f3, a, f3);
        }
        this.c = f2;
        if (igdVar == null) {
            z2 = jgdVar.S;
        } else {
            float f4 = igdVar.d;
            z2 = pl4.z(1.0f, f4, a, f4);
        }
        this.d = z2;
        this.e = igdVar == null ? (-cn.O(44.0f)) * 0.1f : igdVar.e * (1.0f - a);
    }

    public final float a() {
        if (this.h.M >= 1.0f) {
            return 1.0f;
        }
        return jgd.W.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.g) / 320.0f));
    }

    public final void b(Canvas canvas, Paint paint, String str, float f, int i) {
        float a = a();
        boolean z = this.f;
        float f2 = z ? 0.0f : 1.0f;
        float f3 = this.c;
        float z2 = pl4.z(f2, f3, a, f3);
        if (z2 <= 0.0f) {
            return;
        }
        int alpha = paint.getAlpha();
        float measureText = paint.measureText(str);
        canvas.save();
        float d = d() + f;
        float f4 = i;
        float f5 = this.e;
        canvas.translate(d, pl4.z(z ? cn.O(44.0f) * 0.1f : 0.0f, f5, a, f4 + f5));
        float f6 = z ? this.h.S : 1.0f;
        float f7 = this.d;
        float z3 = pl4.z(f6, f7, a, f7);
        canvas.scale(z3, z3, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * z2));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final igd c() {
        jgd jgdVar = this.h;
        return jgdVar.M >= 1.0f ? new igd(jgdVar, d()) : new igd(jgdVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (jgd.W.getInterpolation(this.h.M) * (f - f2)) + f2;
    }

    public igd(jgd jgdVar, float f) {
        this.h = jgdVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public igd(jgd jgdVar, float f, igd igdVar) {
        this.h = jgdVar;
        this.f = igdVar.f;
        this.b = f;
        this.a = f;
        this.c = igdVar.c;
        this.d = igdVar.d;
        this.e = igdVar.e;
        this.g = igdVar.g;
    }
}

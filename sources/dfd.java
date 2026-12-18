// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class dfd {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final /* synthetic */ efd h;

    public dfd(efd efdVar, dfd dfdVar, float f, boolean z) {
        float z2;
        this.h = efdVar;
        this.f = z;
        this.b = f;
        this.a = dfdVar != null ? dfdVar.a : f;
        this.g = (dfdVar == null || z) ? SystemClock.uptimeMillis() : dfdVar.g;
        float f2 = 0.0f;
        float a = (dfdVar == null || !z) ? 0.0f : dfdVar.a();
        if (dfdVar != null) {
            float f3 = dfdVar.c;
            f2 = nk4.z(1.0f, f3, a, f3);
        }
        this.c = f2;
        if (dfdVar == null) {
            z2 = efdVar.S;
        } else {
            float f4 = dfdVar.d;
            z2 = nk4.z(1.0f, f4, a, f4);
        }
        this.d = z2;
        this.e = dfdVar == null ? (-cm.O(44.0f)) * 0.1f : dfdVar.e * (1.0f - a);
    }

    public final float a() {
        if (this.h.M >= 1.0f) {
            return 1.0f;
        }
        return efd.W.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.g) / 320.0f));
    }

    public final void b(Canvas canvas, Paint paint, String str, float f, int i) {
        float a = a();
        boolean z = this.f;
        float f2 = z ? 0.0f : 1.0f;
        float f3 = this.c;
        float z2 = nk4.z(f2, f3, a, f3);
        if (z2 <= 0.0f) {
            return;
        }
        int alpha = paint.getAlpha();
        float measureText = paint.measureText(str);
        canvas.save();
        float d = d() + f;
        float f4 = i;
        float f5 = this.e;
        canvas.translate(d, nk4.z(z ? cm.O(44.0f) * 0.1f : 0.0f, f5, a, f4 + f5));
        float f6 = z ? this.h.S : 1.0f;
        float f7 = this.d;
        float z3 = nk4.z(f6, f7, a, f7);
        canvas.scale(z3, z3, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * z2));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final dfd c() {
        efd efdVar = this.h;
        return efdVar.M >= 1.0f ? new dfd(efdVar, d()) : new dfd(efdVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (efd.W.getInterpolation(this.h.M) * (f - f2)) + f2;
    }

    public dfd(efd efdVar, float f) {
        this.h = efdVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public dfd(efd efdVar, float f, dfd dfdVar) {
        this.h = efdVar;
        this.f = dfdVar.f;
        this.b = f;
        this.a = f;
        this.c = dfdVar.c;
        this.d = dfdVar.d;
        this.e = dfdVar.e;
        this.g = dfdVar.g;
    }
}

// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class evf {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final /* synthetic */ fvf h;

    public evf(fvf fvfVar, evf evfVar, float f, boolean z) {
        float z2;
        this.h = fvfVar;
        this.f = z;
        this.b = f;
        this.a = evfVar != null ? evfVar.a : f;
        this.g = (evfVar == null || z) ? SystemClock.uptimeMillis() : evfVar.g;
        float f2 = 0.0f;
        float a = (evfVar == null || !z) ? 0.0f : evfVar.a();
        if (evfVar != null) {
            float f3 = evfVar.c;
            f2 = sh4.z(1.0f, f3, a, f3);
        }
        this.c = f2;
        if (evfVar == null) {
            z2 = fvfVar.S;
        } else {
            float f4 = evfVar.d;
            z2 = sh4.z(1.0f, f4, a, f4);
        }
        this.d = z2;
        this.e = evfVar == null ? (-nm.O(44.0f)) * 0.1f : evfVar.e * (1.0f - a);
    }

    public final float a() {
        if (this.h.M >= 1.0f) {
            return 1.0f;
        }
        return fvf.W.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.g) / 320.0f));
    }

    public final void b(Canvas canvas, Paint paint, String str, float f, int i) {
        float a = a();
        boolean z = this.f;
        float f2 = z ? 0.0f : 1.0f;
        float f3 = this.c;
        float z2 = sh4.z(f2, f3, a, f3);
        if (z2 <= 0.0f) {
            return;
        }
        int alpha = paint.getAlpha();
        float measureText = paint.measureText(str);
        canvas.save();
        float d = d() + f;
        float f4 = i;
        float f5 = this.e;
        canvas.translate(d, sh4.z(z ? nm.O(44.0f) * 0.1f : 0.0f, f5, a, f4 + f5));
        float f6 = z ? this.h.S : 1.0f;
        float f7 = this.d;
        float z3 = sh4.z(f6, f7, a, f7);
        canvas.scale(z3, z3, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * z2));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final evf c() {
        fvf fvfVar = this.h;
        return fvfVar.M >= 1.0f ? new evf(fvfVar, d()) : new evf(fvfVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (fvf.W.getInterpolation(this.h.M) * (f - f2)) + f2;
    }

    public evf(fvf fvfVar, float f) {
        this.h = fvfVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public evf(fvf fvfVar, float f, evf evfVar) {
        this.h = fvfVar;
        this.f = evfVar.f;
        this.b = f;
        this.a = f;
        this.c = evfVar.c;
        this.d = evfVar.d;
        this.e = evfVar.e;
        this.g = evfVar.g;
    }
}

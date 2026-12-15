// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class r4d {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final /* synthetic */ s4d h;

    public r4d(s4d s4dVar, r4d r4dVar, float f, boolean z) {
        float z2;
        this.h = s4dVar;
        this.f = z;
        this.b = f;
        this.a = r4dVar != null ? r4dVar.a : f;
        this.g = (r4dVar == null || z) ? SystemClock.uptimeMillis() : r4dVar.g;
        float f2 = 0.0f;
        float a = (r4dVar == null || !z) ? 0.0f : r4dVar.a();
        if (r4dVar != null) {
            float f3 = r4dVar.c;
            f2 = io4.z(1.0f, f3, a, f3);
        }
        this.c = f2;
        if (r4dVar == null) {
            z2 = s4dVar.P;
        } else {
            float f4 = r4dVar.d;
            z2 = io4.z(1.0f, f4, a, f4);
        }
        this.d = z2;
        this.e = r4dVar == null ? (-bm.O(44.0f)) * 0.1f : r4dVar.e * (1.0f - a);
    }

    public final float a() {
        if (this.h.J >= 1.0f) {
            return 1.0f;
        }
        return s4d.T.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.g) / 320.0f));
    }

    public final void b(Canvas canvas, Paint paint, String str, float f, int i) {
        float a = a();
        boolean z = this.f;
        float f2 = z ? 0.0f : 1.0f;
        float f3 = this.c;
        float z2 = io4.z(f2, f3, a, f3);
        if (z2 <= 0.0f) {
            return;
        }
        int alpha = paint.getAlpha();
        float measureText = paint.measureText(str);
        canvas.save();
        float d = d() + f;
        float f4 = i;
        float f5 = this.e;
        canvas.translate(d, io4.z(z ? bm.O(44.0f) * 0.1f : 0.0f, f5, a, f4 + f5));
        float f6 = z ? this.h.P : 1.0f;
        float f7 = this.d;
        float z3 = io4.z(f6, f7, a, f7);
        canvas.scale(z3, z3, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * z2));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final r4d c() {
        s4d s4dVar = this.h;
        return s4dVar.J >= 1.0f ? new r4d(s4dVar, d()) : new r4d(s4dVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (s4d.T.getInterpolation(this.h.J) * (f - f2)) + f2;
    }

    public r4d(s4d s4dVar, float f) {
        this.h = s4dVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public r4d(s4d s4dVar, float f, r4d r4dVar) {
        this.h = s4dVar;
        this.f = r4dVar.f;
        this.b = f;
        this.a = f;
        this.c = r4dVar.c;
        this.d = r4dVar.d;
        this.e = r4dVar.e;
        this.g = r4dVar.g;
    }
}

// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class h4d {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final /* synthetic */ i4d h;

    public h4d(i4d i4dVar, h4d h4dVar, float f, boolean z) {
        float z2;
        this.h = i4dVar;
        this.f = z;
        this.b = f;
        this.a = h4dVar != null ? h4dVar.a : f;
        this.g = (h4dVar == null || z) ? SystemClock.uptimeMillis() : h4dVar.g;
        float f2 = 0.0f;
        float a = (h4dVar == null || !z) ? 0.0f : h4dVar.a();
        if (h4dVar != null) {
            float f3 = h4dVar.c;
            f2 = go4.z(1.0f, f3, a, f3);
        }
        this.c = f2;
        if (h4dVar == null) {
            z2 = i4dVar.P;
        } else {
            float f4 = h4dVar.d;
            z2 = go4.z(1.0f, f4, a, f4);
        }
        this.d = z2;
        this.e = h4dVar == null ? (-bm.O(44.0f)) * 0.1f : h4dVar.e * (1.0f - a);
    }

    public final float a() {
        if (this.h.J >= 1.0f) {
            return 1.0f;
        }
        return i4d.T.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.g) / 320.0f));
    }

    public final void b(Canvas canvas, Paint paint, String str, float f, int i) {
        float a = a();
        boolean z = this.f;
        float f2 = z ? 0.0f : 1.0f;
        float f3 = this.c;
        float z2 = go4.z(f2, f3, a, f3);
        if (z2 <= 0.0f) {
            return;
        }
        int alpha = paint.getAlpha();
        float measureText = paint.measureText(str);
        canvas.save();
        float d = d() + f;
        float f4 = i;
        float f5 = this.e;
        canvas.translate(d, go4.z(z ? bm.O(44.0f) * 0.1f : 0.0f, f5, a, f4 + f5));
        float f6 = z ? this.h.P : 1.0f;
        float f7 = this.d;
        float z3 = go4.z(f6, f7, a, f7);
        canvas.scale(z3, z3, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * z2));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final h4d c() {
        i4d i4dVar = this.h;
        return i4dVar.J >= 1.0f ? new h4d(i4dVar, d()) : new h4d(i4dVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (i4d.T.getInterpolation(this.h.J) * (f - f2)) + f2;
    }

    public h4d(i4d i4dVar, float f) {
        this.h = i4dVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public h4d(i4d i4dVar, float f, h4d h4dVar) {
        this.h = i4dVar;
        this.f = h4dVar.f;
        this.b = f;
        this.a = f;
        this.c = h4dVar.c;
        this.d = h4dVar.d;
        this.e = h4dVar.e;
        this.g = h4dVar.g;
    }
}

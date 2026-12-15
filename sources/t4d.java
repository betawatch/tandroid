// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class t4d {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final /* synthetic */ u4d h;

    public t4d(u4d u4dVar, t4d t4dVar, float f, boolean z) {
        float z2;
        this.h = u4dVar;
        this.f = z;
        this.b = f;
        this.a = t4dVar != null ? t4dVar.a : f;
        this.g = (t4dVar == null || z) ? SystemClock.uptimeMillis() : t4dVar.g;
        float f2 = 0.0f;
        float a = (t4dVar == null || !z) ? 0.0f : t4dVar.a();
        if (t4dVar != null) {
            float f3 = t4dVar.c;
            f2 = jo4.z(1.0f, f3, a, f3);
        }
        this.c = f2;
        if (t4dVar == null) {
            z2 = u4dVar.P;
        } else {
            float f4 = t4dVar.d;
            z2 = jo4.z(1.0f, f4, a, f4);
        }
        this.d = z2;
        this.e = t4dVar == null ? (-bm.O(44.0f)) * 0.1f : t4dVar.e * (1.0f - a);
    }

    public final float a() {
        if (this.h.J >= 1.0f) {
            return 1.0f;
        }
        return u4d.T.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.g) / 320.0f));
    }

    public final void b(Canvas canvas, Paint paint, String str, float f, int i) {
        float a = a();
        boolean z = this.f;
        float f2 = z ? 0.0f : 1.0f;
        float f3 = this.c;
        float z2 = jo4.z(f2, f3, a, f3);
        if (z2 <= 0.0f) {
            return;
        }
        int alpha = paint.getAlpha();
        float measureText = paint.measureText(str);
        canvas.save();
        float d = d() + f;
        float f4 = i;
        float f5 = this.e;
        canvas.translate(d, jo4.z(z ? bm.O(44.0f) * 0.1f : 0.0f, f5, a, f4 + f5));
        float f6 = z ? this.h.P : 1.0f;
        float f7 = this.d;
        float z3 = jo4.z(f6, f7, a, f7);
        canvas.scale(z3, z3, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * z2));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final t4d c() {
        u4d u4dVar = this.h;
        return u4dVar.J >= 1.0f ? new t4d(u4dVar, d()) : new t4d(u4dVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (u4d.T.getInterpolation(this.h.J) * (f - f2)) + f2;
    }

    public t4d(u4d u4dVar, float f) {
        this.h = u4dVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public t4d(u4d u4dVar, float f, t4d t4dVar) {
        this.h = u4dVar;
        this.f = t4dVar.f;
        this.b = f;
        this.a = f;
        this.c = t4dVar.c;
        this.d = t4dVar.d;
        this.e = t4dVar.e;
        this.g = t4dVar.g;
    }
}

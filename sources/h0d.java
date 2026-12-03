// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class h0d {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final /* synthetic */ i0d h;

    public h0d(i0d i0dVar, h0d h0dVar, float f, boolean z) {
        float A;
        this.h = i0dVar;
        this.f = z;
        this.b = f;
        this.a = h0dVar != null ? h0dVar.a : f;
        this.g = (h0dVar == null || z) ? SystemClock.uptimeMillis() : h0dVar.g;
        float f2 = 0.0f;
        float a = (h0dVar == null || !z) ? 0.0f : h0dVar.a();
        if (h0dVar != null) {
            float f3 = h0dVar.c;
            f2 = ig4.A(1.0f, f3, a, f3);
        }
        this.c = f2;
        if (h0dVar == null) {
            A = i0dVar.P;
        } else {
            float f4 = h0dVar.d;
            A = ig4.A(1.0f, f4, a, f4);
        }
        this.d = A;
        this.e = h0dVar == null ? (-ol.O(44.0f)) * 0.1f : h0dVar.e * (1.0f - a);
    }

    public final float a() {
        if (this.h.J >= 1.0f) {
            return 1.0f;
        }
        return i0d.T.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.g) / 320.0f));
    }

    public final void b(Canvas canvas, Paint paint, String str, float f, int i) {
        float a = a();
        boolean z = this.f;
        float f2 = z ? 0.0f : 1.0f;
        float f3 = this.c;
        float A = ig4.A(f2, f3, a, f3);
        if (A <= 0.0f) {
            return;
        }
        int alpha = paint.getAlpha();
        float measureText = paint.measureText(str);
        canvas.save();
        float d = d() + f;
        float f4 = i;
        float f5 = this.e;
        canvas.translate(d, ig4.A(z ? ol.O(44.0f) * 0.1f : 0.0f, f5, a, f4 + f5));
        float f6 = z ? this.h.P : 1.0f;
        float f7 = this.d;
        float A2 = ig4.A(f6, f7, a, f7);
        canvas.scale(A2, A2, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * A));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final h0d c() {
        i0d i0dVar = this.h;
        return i0dVar.J >= 1.0f ? new h0d(i0dVar, d()) : new h0d(i0dVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (i0d.T.getInterpolation(this.h.J) * (f - f2)) + f2;
    }

    public h0d(i0d i0dVar, float f) {
        this.h = i0dVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public h0d(i0d i0dVar, float f, h0d h0dVar) {
        this.h = i0dVar;
        this.f = h0dVar.f;
        this.b = f;
        this.a = f;
        this.c = h0dVar.c;
        this.d = h0dVar.d;
        this.e = h0dVar.e;
        this.g = h0dVar.g;
    }
}

// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class i0d {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final /* synthetic */ j0d h;

    public i0d(j0d j0dVar, i0d i0dVar, float f, boolean z) {
        float A;
        this.h = j0dVar;
        this.f = z;
        this.b = f;
        this.a = i0dVar != null ? i0dVar.a : f;
        this.g = (i0dVar == null || z) ? SystemClock.uptimeMillis() : i0dVar.g;
        float f2 = 0.0f;
        float a = (i0dVar == null || !z) ? 0.0f : i0dVar.a();
        if (i0dVar != null) {
            float f3 = i0dVar.c;
            f2 = jg4.A(1.0f, f3, a, f3);
        }
        this.c = f2;
        if (i0dVar == null) {
            A = j0dVar.P;
        } else {
            float f4 = i0dVar.d;
            A = jg4.A(1.0f, f4, a, f4);
        }
        this.d = A;
        this.e = i0dVar == null ? (-ol.O(44.0f)) * 0.1f : i0dVar.e * (1.0f - a);
    }

    public final float a() {
        if (this.h.J >= 1.0f) {
            return 1.0f;
        }
        return j0d.T.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.g) / 320.0f));
    }

    public final void b(Canvas canvas, Paint paint, String str, float f, int i) {
        float a = a();
        boolean z = this.f;
        float f2 = z ? 0.0f : 1.0f;
        float f3 = this.c;
        float A = jg4.A(f2, f3, a, f3);
        if (A <= 0.0f) {
            return;
        }
        int alpha = paint.getAlpha();
        float measureText = paint.measureText(str);
        canvas.save();
        float d = d() + f;
        float f4 = i;
        float f5 = this.e;
        canvas.translate(d, jg4.A(z ? ol.O(44.0f) * 0.1f : 0.0f, f5, a, f4 + f5));
        float f6 = z ? this.h.P : 1.0f;
        float f7 = this.d;
        float A2 = jg4.A(f6, f7, a, f7);
        canvas.scale(A2, A2, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * A));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final i0d c() {
        j0d j0dVar = this.h;
        return j0dVar.J >= 1.0f ? new i0d(j0dVar, d()) : new i0d(j0dVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (j0d.T.getInterpolation(this.h.J) * (f - f2)) + f2;
    }

    public i0d(j0d j0dVar, float f) {
        this.h = j0dVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public i0d(j0d j0dVar, float f, i0d i0dVar) {
        this.h = j0dVar;
        this.f = i0dVar.f;
        this.b = f;
        this.a = f;
        this.c = i0dVar.c;
        this.d = i0dVar.d;
        this.e = i0dVar.e;
        this.g = i0dVar.g;
    }
}

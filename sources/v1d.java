// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class v1d {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final /* synthetic */ w1d h;

    public v1d(w1d w1dVar, v1d v1dVar, float f, boolean z) {
        float A;
        this.h = w1dVar;
        this.f = z;
        this.b = f;
        this.a = v1dVar != null ? v1dVar.a : f;
        this.g = (v1dVar == null || z) ? SystemClock.uptimeMillis() : v1dVar.g;
        float f2 = 0.0f;
        float a = (v1dVar == null || !z) ? 0.0f : v1dVar.a();
        if (v1dVar != null) {
            float f3 = v1dVar.c;
            f2 = tg4.A(1.0f, f3, a, f3);
        }
        this.c = f2;
        if (v1dVar == null) {
            A = w1dVar.P;
        } else {
            float f4 = v1dVar.d;
            A = tg4.A(1.0f, f4, a, f4);
        }
        this.d = A;
        this.e = v1dVar == null ? (-pl.O(44.0f)) * 0.1f : v1dVar.e * (1.0f - a);
    }

    public final float a() {
        if (this.h.J >= 1.0f) {
            return 1.0f;
        }
        return w1d.T.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.g) / 320.0f));
    }

    public final void b(Canvas canvas, Paint paint, String str, float f, int i) {
        float a = a();
        boolean z = this.f;
        float f2 = z ? 0.0f : 1.0f;
        float f3 = this.c;
        float A = tg4.A(f2, f3, a, f3);
        if (A <= 0.0f) {
            return;
        }
        int alpha = paint.getAlpha();
        float measureText = paint.measureText(str);
        canvas.save();
        float d = d() + f;
        float f4 = i;
        float f5 = this.e;
        canvas.translate(d, tg4.A(z ? pl.O(44.0f) * 0.1f : 0.0f, f5, a, f4 + f5));
        float f6 = z ? this.h.P : 1.0f;
        float f7 = this.d;
        float A2 = tg4.A(f6, f7, a, f7);
        canvas.scale(A2, A2, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * A));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final v1d c() {
        w1d w1dVar = this.h;
        return w1dVar.J >= 1.0f ? new v1d(w1dVar, d()) : new v1d(w1dVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (w1d.T.getInterpolation(this.h.J) * (f - f2)) + f2;
    }

    public v1d(w1d w1dVar, float f) {
        this.h = w1dVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public v1d(w1d w1dVar, float f, v1d v1dVar) {
        this.h = w1dVar;
        this.f = v1dVar.f;
        this.b = f;
        this.a = f;
        this.c = v1dVar.c;
        this.d = v1dVar.d;
        this.e = v1dVar.e;
        this.g = v1dVar.g;
    }
}

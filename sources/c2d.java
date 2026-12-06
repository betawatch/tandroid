// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class c2d {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final /* synthetic */ d2d h;

    public c2d(d2d d2dVar, c2d c2dVar, float f, boolean z) {
        float A;
        this.h = d2dVar;
        this.f = z;
        this.b = f;
        this.a = c2dVar != null ? c2dVar.a : f;
        this.g = (c2dVar == null || z) ? SystemClock.uptimeMillis() : c2dVar.g;
        float f2 = 0.0f;
        float a = (c2dVar == null || !z) ? 0.0f : c2dVar.a();
        if (c2dVar != null) {
            float f3 = c2dVar.c;
            f2 = xg4.A(1.0f, f3, a, f3);
        }
        this.c = f2;
        if (c2dVar == null) {
            A = d2dVar.P;
        } else {
            float f4 = c2dVar.d;
            A = xg4.A(1.0f, f4, a, f4);
        }
        this.d = A;
        this.e = c2dVar == null ? (-ul.O(44.0f)) * 0.1f : c2dVar.e * (1.0f - a);
    }

    public final float a() {
        if (this.h.J >= 1.0f) {
            return 1.0f;
        }
        return d2d.T.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.g) / 320.0f));
    }

    public final void b(Canvas canvas, Paint paint, String str, float f, int i) {
        float a = a();
        boolean z = this.f;
        float f2 = z ? 0.0f : 1.0f;
        float f3 = this.c;
        float A = xg4.A(f2, f3, a, f3);
        if (A <= 0.0f) {
            return;
        }
        int alpha = paint.getAlpha();
        float measureText = paint.measureText(str);
        canvas.save();
        float d = d() + f;
        float f4 = i;
        float f5 = this.e;
        canvas.translate(d, xg4.A(z ? ul.O(44.0f) * 0.1f : 0.0f, f5, a, f4 + f5));
        float f6 = z ? this.h.P : 1.0f;
        float f7 = this.d;
        float A2 = xg4.A(f6, f7, a, f7);
        canvas.scale(A2, A2, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * A));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final c2d c() {
        d2d d2dVar = this.h;
        return d2dVar.J >= 1.0f ? new c2d(d2dVar, d()) : new c2d(d2dVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (d2d.T.getInterpolation(this.h.J) * (f - f2)) + f2;
    }

    public c2d(d2d d2dVar, float f) {
        this.h = d2dVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public c2d(d2d d2dVar, float f, c2d c2dVar) {
        this.h = d2dVar;
        this.f = c2dVar.f;
        this.b = f;
        this.a = f;
        this.c = c2dVar.c;
        this.d = c2dVar.d;
        this.e = c2dVar.e;
        this.g = c2dVar.g;
    }
}

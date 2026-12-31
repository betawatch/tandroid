// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class c3g {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final /* synthetic */ d3g h;

    public c3g(d3g d3gVar, c3g c3gVar, float f, boolean z) {
        float A;
        this.h = d3gVar;
        this.f = z;
        this.b = f;
        this.a = c3gVar != null ? c3gVar.a : f;
        this.g = (c3gVar == null || z) ? SystemClock.uptimeMillis() : c3gVar.g;
        float f2 = 0.0f;
        float a = (c3gVar == null || !z) ? 0.0f : c3gVar.a();
        if (c3gVar != null) {
            float f3 = c3gVar.c;
            f2 = of4.A(1.0f, f3, a, f3);
        }
        this.c = f2;
        if (c3gVar == null) {
            A = d3gVar.S;
        } else {
            float f4 = c3gVar.d;
            A = of4.A(1.0f, f4, a, f4);
        }
        this.d = A;
        this.e = c3gVar == null ? (-pm.O(44.0f)) * 0.1f : c3gVar.e * (1.0f - a);
    }

    public final float a() {
        if (this.h.M >= 1.0f) {
            return 1.0f;
        }
        return d3g.W.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.g) / 320.0f));
    }

    public final void b(Canvas canvas, Paint paint, String str, float f, int i) {
        float a = a();
        boolean z = this.f;
        float f2 = z ? 0.0f : 1.0f;
        float f3 = this.c;
        float A = of4.A(f2, f3, a, f3);
        if (A <= 0.0f) {
            return;
        }
        int alpha = paint.getAlpha();
        float measureText = paint.measureText(str);
        canvas.save();
        float d = d() + f;
        float f4 = i;
        float f5 = this.e;
        canvas.translate(d, of4.A(z ? pm.O(44.0f) * 0.1f : 0.0f, f5, a, f4 + f5));
        float f6 = z ? this.h.S : 1.0f;
        float f7 = this.d;
        float A2 = of4.A(f6, f7, a, f7);
        canvas.scale(A2, A2, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * A));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final c3g c() {
        d3g d3gVar = this.h;
        return d3gVar.M >= 1.0f ? new c3g(d3gVar, d()) : new c3g(d3gVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (d3g.W.getInterpolation(this.h.M) * (f - f2)) + f2;
    }

    public c3g(d3g d3gVar, float f) {
        this.h = d3gVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public c3g(d3g d3gVar, float f, c3g c3gVar) {
        this.h = d3gVar;
        this.f = c3gVar.f;
        this.b = f;
        this.a = f;
        this.c = c3gVar.c;
        this.d = c3gVar.d;
        this.e = c3gVar.e;
        this.g = c3gVar.g;
    }
}

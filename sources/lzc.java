// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class lzc {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final /* synthetic */ mzc h;

    public lzc(mzc mzcVar, lzc lzcVar, float f, boolean z) {
        float A;
        this.h = mzcVar;
        this.f = z;
        this.b = f;
        this.a = lzcVar != null ? lzcVar.a : f;
        this.g = (lzcVar == null || z) ? SystemClock.uptimeMillis() : lzcVar.g;
        float f2 = 0.0f;
        float a = (lzcVar == null || !z) ? 0.0f : lzcVar.a();
        if (lzcVar != null) {
            float f3 = lzcVar.c;
            f2 = of4.A(1.0f, f3, a, f3);
        }
        this.c = f2;
        if (lzcVar == null) {
            A = mzcVar.P;
        } else {
            float f4 = lzcVar.d;
            A = of4.A(1.0f, f4, a, f4);
        }
        this.d = A;
        this.e = lzcVar == null ? (-gl.O(44.0f)) * 0.1f : lzcVar.e * (1.0f - a);
    }

    public final float a() {
        if (this.h.J >= 1.0f) {
            return 1.0f;
        }
        return mzc.T.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.g) / 320.0f));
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
        canvas.translate(d, of4.A(z ? gl.O(44.0f) * 0.1f : 0.0f, f5, a, f4 + f5));
        float f6 = z ? this.h.P : 1.0f;
        float f7 = this.d;
        float A2 = of4.A(f6, f7, a, f7);
        canvas.scale(A2, A2, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * A));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final lzc c() {
        mzc mzcVar = this.h;
        return mzcVar.J >= 1.0f ? new lzc(mzcVar, d()) : new lzc(mzcVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (mzc.T.getInterpolation(this.h.J) * (f - f2)) + f2;
    }

    public lzc(mzc mzcVar, float f) {
        this.h = mzcVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public lzc(mzc mzcVar, float f, lzc lzcVar) {
        this.h = mzcVar;
        this.f = lzcVar.f;
        this.b = f;
        this.a = f;
        this.c = lzcVar.c;
        this.d = lzcVar.d;
        this.e = lzcVar.e;
        this.g = lzcVar.g;
    }
}

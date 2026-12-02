// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class nzc {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final /* synthetic */ ozc h;

    public nzc(ozc ozcVar, nzc nzcVar, float f, boolean z) {
        float A;
        this.h = ozcVar;
        this.f = z;
        this.b = f;
        this.a = nzcVar != null ? nzcVar.a : f;
        this.g = (nzcVar == null || z) ? SystemClock.uptimeMillis() : nzcVar.g;
        float f2 = 0.0f;
        float a = (nzcVar == null || !z) ? 0.0f : nzcVar.a();
        if (nzcVar != null) {
            float f3 = nzcVar.c;
            f2 = nf4.A(1.0f, f3, a, f3);
        }
        this.c = f2;
        if (nzcVar == null) {
            A = ozcVar.P;
        } else {
            float f4 = nzcVar.d;
            A = nf4.A(1.0f, f4, a, f4);
        }
        this.d = A;
        this.e = nzcVar == null ? (-gl.O(44.0f)) * 0.1f : nzcVar.e * (1.0f - a);
    }

    public final float a() {
        if (this.h.J >= 1.0f) {
            return 1.0f;
        }
        return ozc.T.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.g) / 320.0f));
    }

    public final void b(Canvas canvas, Paint paint, String str, float f, int i) {
        float a = a();
        boolean z = this.f;
        float f2 = z ? 0.0f : 1.0f;
        float f3 = this.c;
        float A = nf4.A(f2, f3, a, f3);
        if (A <= 0.0f) {
            return;
        }
        int alpha = paint.getAlpha();
        float measureText = paint.measureText(str);
        canvas.save();
        float d = d() + f;
        float f4 = i;
        float f5 = this.e;
        canvas.translate(d, nf4.A(z ? gl.O(44.0f) * 0.1f : 0.0f, f5, a, f4 + f5));
        float f6 = z ? this.h.P : 1.0f;
        float f7 = this.d;
        float A2 = nf4.A(f6, f7, a, f7);
        canvas.scale(A2, A2, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * A));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final nzc c() {
        ozc ozcVar = this.h;
        return ozcVar.J >= 1.0f ? new nzc(ozcVar, d()) : new nzc(ozcVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (ozc.T.getInterpolation(this.h.J) * (f - f2)) + f2;
    }

    public nzc(ozc ozcVar, float f) {
        this.h = ozcVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public nzc(ozc ozcVar, float f, nzc nzcVar) {
        this.h = ozcVar;
        this.f = nzcVar.f;
        this.b = f;
        this.a = f;
        this.c = nzcVar.c;
        this.d = nzcVar.d;
        this.e = nzcVar.e;
        this.g = nzcVar.g;
    }
}

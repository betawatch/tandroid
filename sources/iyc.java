// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class iyc {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final /* synthetic */ jyc h;

    public iyc(jyc jycVar, iyc iycVar, float f, boolean z) {
        float A;
        this.h = jycVar;
        this.f = z;
        this.b = f;
        this.a = iycVar != null ? iycVar.a : f;
        this.g = (iycVar == null || z) ? SystemClock.uptimeMillis() : iycVar.g;
        float f2 = 0.0f;
        float a = (iycVar == null || !z) ? 0.0f : iycVar.a();
        if (iycVar != null) {
            float f3 = iycVar.c;
            f2 = se4.A(1.0f, f3, a, f3);
        }
        this.c = f2;
        if (iycVar == null) {
            A = jycVar.P;
        } else {
            float f4 = iycVar.d;
            A = se4.A(1.0f, f4, a, f4);
        }
        this.d = A;
        this.e = iycVar == null ? (-hl.O(44.0f)) * 0.1f : iycVar.e * (1.0f - a);
    }

    public final float a() {
        if (this.h.J >= 1.0f) {
            return 1.0f;
        }
        return jyc.T.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.g) / 320.0f));
    }

    public final void b(Canvas canvas, Paint paint, String str, float f, int i) {
        float a = a();
        boolean z = this.f;
        float f2 = z ? 0.0f : 1.0f;
        float f3 = this.c;
        float A = se4.A(f2, f3, a, f3);
        if (A <= 0.0f) {
            return;
        }
        int alpha = paint.getAlpha();
        float measureText = paint.measureText(str);
        canvas.save();
        float d = d() + f;
        float f4 = i;
        float f5 = this.e;
        canvas.translate(d, se4.A(z ? hl.O(44.0f) * 0.1f : 0.0f, f5, a, f4 + f5));
        float f6 = z ? this.h.P : 1.0f;
        float f7 = this.d;
        float A2 = se4.A(f6, f7, a, f7);
        canvas.scale(A2, A2, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * A));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final iyc c() {
        jyc jycVar = this.h;
        return jycVar.J >= 1.0f ? new iyc(jycVar, d()) : new iyc(jycVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (jyc.T.getInterpolation(this.h.J) * (f - f2)) + f2;
    }

    public iyc(jyc jycVar, float f) {
        this.h = jycVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public iyc(jyc jycVar, float f, iyc iycVar) {
        this.h = jycVar;
        this.f = iycVar.f;
        this.b = f;
        this.a = f;
        this.c = iycVar.c;
        this.d = iycVar.d;
        this.e = iycVar.e;
        this.g = iycVar.g;
    }
}

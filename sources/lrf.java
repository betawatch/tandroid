// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class lrf {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final /* synthetic */ mrf h;

    public lrf(mrf mrfVar, lrf lrfVar, float f, boolean z) {
        float z2;
        this.h = mrfVar;
        this.f = z;
        this.b = f;
        this.a = lrfVar != null ? lrfVar.a : f;
        this.g = (lrfVar == null || z) ? SystemClock.uptimeMillis() : lrfVar.g;
        float f2 = 0.0f;
        float a = (lrfVar == null || !z) ? 0.0f : lrfVar.a();
        if (lrfVar != null) {
            float f3 = lrfVar.c;
            f2 = rh4.z(1.0f, f3, a, f3);
        }
        this.c = f2;
        if (lrfVar == null) {
            z2 = mrfVar.S;
        } else {
            float f4 = lrfVar.d;
            z2 = rh4.z(1.0f, f4, a, f4);
        }
        this.d = z2;
        this.e = lrfVar == null ? (-nm.O(44.0f)) * 0.1f : lrfVar.e * (1.0f - a);
    }

    public final float a() {
        if (this.h.M >= 1.0f) {
            return 1.0f;
        }
        return mrf.W.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.g) / 320.0f));
    }

    public final void b(Canvas canvas, Paint paint, String str, float f, int i) {
        float a = a();
        boolean z = this.f;
        float f2 = z ? 0.0f : 1.0f;
        float f3 = this.c;
        float z2 = rh4.z(f2, f3, a, f3);
        if (z2 <= 0.0f) {
            return;
        }
        int alpha = paint.getAlpha();
        float measureText = paint.measureText(str);
        canvas.save();
        float d = d() + f;
        float f4 = i;
        float f5 = this.e;
        canvas.translate(d, rh4.z(z ? nm.O(44.0f) * 0.1f : 0.0f, f5, a, f4 + f5));
        float f6 = z ? this.h.S : 1.0f;
        float f7 = this.d;
        float z3 = rh4.z(f6, f7, a, f7);
        canvas.scale(z3, z3, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * z2));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final lrf c() {
        mrf mrfVar = this.h;
        return mrfVar.M >= 1.0f ? new lrf(mrfVar, d()) : new lrf(mrfVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (mrf.W.getInterpolation(this.h.M) * (f - f2)) + f2;
    }

    public lrf(mrf mrfVar, float f) {
        this.h = mrfVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public lrf(mrf mrfVar, float f, lrf lrfVar) {
        this.h = mrfVar;
        this.f = lrfVar.f;
        this.b = f;
        this.a = f;
        this.c = lrfVar.c;
        this.d = lrfVar.d;
        this.e = lrfVar.e;
        this.g = lrfVar.g;
    }
}

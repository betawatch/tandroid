// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class a1f {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final /* synthetic */ b1f h;

    public a1f(b1f b1fVar, a1f a1fVar, float f, boolean z) {
        float z2;
        this.h = b1fVar;
        this.f = z;
        this.b = f;
        this.a = a1fVar != null ? a1fVar.a : f;
        this.g = (a1fVar == null || z) ? SystemClock.uptimeMillis() : a1fVar.g;
        float f2 = 0.0f;
        float a = (a1fVar == null || !z) ? 0.0f : a1fVar.a();
        if (a1fVar != null) {
            float f3 = a1fVar.c;
            f2 = kl4.z(1.0f, f3, a, f3);
        }
        this.c = f2;
        if (a1fVar == null) {
            z2 = b1fVar.S;
        } else {
            float f4 = a1fVar.d;
            z2 = kl4.z(1.0f, f4, a, f4);
        }
        this.d = z2;
        this.e = a1fVar == null ? (-an.O(44.0f)) * 0.1f : a1fVar.e * (1.0f - a);
    }

    public final float a() {
        if (this.h.M >= 1.0f) {
            return 1.0f;
        }
        return b1f.W.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.g) / 320.0f));
    }

    public final void b(Canvas canvas, Paint paint, String str, float f, int i) {
        float a = a();
        boolean z = this.f;
        float f2 = z ? 0.0f : 1.0f;
        float f3 = this.c;
        float z2 = kl4.z(f2, f3, a, f3);
        if (z2 <= 0.0f) {
            return;
        }
        int alpha = paint.getAlpha();
        float measureText = paint.measureText(str);
        canvas.save();
        float d = d() + f;
        float f4 = i;
        float f5 = this.e;
        canvas.translate(d, kl4.z(z ? an.O(44.0f) * 0.1f : 0.0f, f5, a, f4 + f5));
        float f6 = z ? this.h.S : 1.0f;
        float f7 = this.d;
        float z3 = kl4.z(f6, f7, a, f7);
        canvas.scale(z3, z3, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * z2));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final a1f c() {
        b1f b1fVar = this.h;
        return b1fVar.M >= 1.0f ? new a1f(b1fVar, d()) : new a1f(b1fVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (b1f.W.getInterpolation(this.h.M) * (f - f2)) + f2;
    }

    public a1f(b1f b1fVar, float f) {
        this.h = b1fVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public a1f(b1f b1fVar, float f, a1f a1fVar) {
        this.h = b1fVar;
        this.f = a1fVar.f;
        this.b = f;
        this.a = f;
        this.c = a1fVar.c;
        this.d = a1fVar.d;
        this.e = a1fVar.e;
        this.g = a1fVar.g;
    }
}

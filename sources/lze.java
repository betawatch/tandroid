// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class lze {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final /* synthetic */ mze h;

    public lze(mze mzeVar, lze lzeVar, float f, boolean z) {
        float z2;
        this.h = mzeVar;
        this.f = z;
        this.b = f;
        this.a = lzeVar != null ? lzeVar.a : f;
        this.g = (lzeVar == null || z) ? SystemClock.uptimeMillis() : lzeVar.g;
        float f2 = 0.0f;
        float a = (lzeVar == null || !z) ? 0.0f : lzeVar.a();
        if (lzeVar != null) {
            float f3 = lzeVar.c;
            f2 = jl4.z(1.0f, f3, a, f3);
        }
        this.c = f2;
        if (lzeVar == null) {
            z2 = mzeVar.S;
        } else {
            float f4 = lzeVar.d;
            z2 = jl4.z(1.0f, f4, a, f4);
        }
        this.d = z2;
        this.e = lzeVar == null ? (-an.O(44.0f)) * 0.1f : lzeVar.e * (1.0f - a);
    }

    public final float a() {
        if (this.h.M >= 1.0f) {
            return 1.0f;
        }
        return mze.W.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.g) / 320.0f));
    }

    public final void b(Canvas canvas, Paint paint, String str, float f, int i) {
        float a = a();
        boolean z = this.f;
        float f2 = z ? 0.0f : 1.0f;
        float f3 = this.c;
        float z2 = jl4.z(f2, f3, a, f3);
        if (z2 <= 0.0f) {
            return;
        }
        int alpha = paint.getAlpha();
        float measureText = paint.measureText(str);
        canvas.save();
        float d = d() + f;
        float f4 = i;
        float f5 = this.e;
        canvas.translate(d, jl4.z(z ? an.O(44.0f) * 0.1f : 0.0f, f5, a, f4 + f5));
        float f6 = z ? this.h.S : 1.0f;
        float f7 = this.d;
        float z3 = jl4.z(f6, f7, a, f7);
        canvas.scale(z3, z3, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * z2));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final lze c() {
        mze mzeVar = this.h;
        return mzeVar.M >= 1.0f ? new lze(mzeVar, d()) : new lze(mzeVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (mze.W.getInterpolation(this.h.M) * (f - f2)) + f2;
    }

    public lze(mze mzeVar, float f) {
        this.h = mzeVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public lze(mze mzeVar, float f, lze lzeVar) {
        this.h = mzeVar;
        this.f = lzeVar.f;
        this.b = f;
        this.a = f;
        this.c = lzeVar.c;
        this.d = lzeVar.d;
        this.e = lzeVar.e;
        this.g = lzeVar.g;
    }
}

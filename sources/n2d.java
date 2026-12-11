// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class n2d {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final /* synthetic */ o2d h;

    public n2d(o2d o2dVar, n2d n2dVar, float f, boolean z) {
        float A;
        this.h = o2dVar;
        this.f = z;
        this.b = f;
        this.a = n2dVar != null ? n2dVar.a : f;
        this.g = (n2dVar == null || z) ? SystemClock.uptimeMillis() : n2dVar.g;
        float f2 = 0.0f;
        float a = (n2dVar == null || !z) ? 0.0f : n2dVar.a();
        if (n2dVar != null) {
            float f3 = n2dVar.c;
            f2 = ah4.A(1.0f, f3, a, f3);
        }
        this.c = f2;
        if (n2dVar == null) {
            A = o2dVar.P;
        } else {
            float f4 = n2dVar.d;
            A = ah4.A(1.0f, f4, a, f4);
        }
        this.d = A;
        this.e = n2dVar == null ? (-am.O(44.0f)) * 0.1f : n2dVar.e * (1.0f - a);
    }

    public final float a() {
        if (this.h.J >= 1.0f) {
            return 1.0f;
        }
        return o2d.T.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.g) / 320.0f));
    }

    public final void b(Canvas canvas, Paint paint, String str, float f, int i) {
        float a = a();
        boolean z = this.f;
        float f2 = z ? 0.0f : 1.0f;
        float f3 = this.c;
        float A = ah4.A(f2, f3, a, f3);
        if (A <= 0.0f) {
            return;
        }
        int alpha = paint.getAlpha();
        float measureText = paint.measureText(str);
        canvas.save();
        float d = d() + f;
        float f4 = i;
        float f5 = this.e;
        canvas.translate(d, ah4.A(z ? am.O(44.0f) * 0.1f : 0.0f, f5, a, f4 + f5));
        float f6 = z ? this.h.P : 1.0f;
        float f7 = this.d;
        float A2 = ah4.A(f6, f7, a, f7);
        canvas.scale(A2, A2, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * A));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final n2d c() {
        o2d o2dVar = this.h;
        return o2dVar.J >= 1.0f ? new n2d(o2dVar, d()) : new n2d(o2dVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (o2d.T.getInterpolation(this.h.J) * (f - f2)) + f2;
    }

    public n2d(o2d o2dVar, float f) {
        this.h = o2dVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public n2d(o2d o2dVar, float f, n2d n2dVar) {
        this.h = o2dVar;
        this.f = n2dVar.f;
        this.b = f;
        this.a = f;
        this.c = n2dVar.c;
        this.d = n2dVar.d;
        this.e = n2dVar.e;
        this.g = n2dVar.g;
    }
}

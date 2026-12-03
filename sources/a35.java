// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import java.util.Iterator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class a35 implements x25, im0, g25 {
    public final x25 a;
    public final x25 b;
    public final be9 c = new be9(0, false);
    public float d;

    public a35(x25 x25Var, x25 x25Var2) {
        this.a = x25Var;
        this.b = x25Var2;
    }

    public static g25 i(x25 x25Var) {
        if (x25Var instanceof g25) {
            g25 g25Var = (g25) x25Var;
            if (g25Var.h()) {
                return g25Var;
            }
        }
        return null;
    }

    @Override // g25
    public final int a() {
        return j().a();
    }

    @Override // im0
    public final hm0 b() {
        hm0 hm0Var = new hm0(this, this, this);
        c(hm0Var);
        return hm0Var;
    }

    @Override // im0
    public final void c(hm0 hm0Var) {
        this.c.add(hm0Var);
    }

    @Override // g25
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        float f4;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        if (this.d < 1.0f) {
            f3 = f;
            f4 = f2;
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            i(this.a).d(f3, f4, i2, canvas2, rectF2);
        } else {
            f3 = f;
            f4 = f2;
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
        }
        float f5 = this.d;
        if (f5 > 0.0f) {
            if (f5 < 1.0f) {
                canvas2.saveLayerAlpha(null, (int) (f5 * 255.0f));
            }
            RectF rectF3 = rectF2;
            Canvas canvas3 = canvas2;
            int i3 = i2;
            i(this.b).d(f3, f4, i3, canvas3, rectF3);
            if (this.d < 1.0f) {
                canvas3.restore();
            }
        }
    }

    @Override // x25
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        float f6;
        float f7;
        float f8;
        Canvas canvas2;
        if (this.d < 1.0f) {
            this.a.e(f, f2, f3, f4, canvas);
            f5 = f;
            canvas2 = canvas;
            f8 = f4;
            f7 = f3;
            f6 = f2;
        } else {
            f5 = f;
            f6 = f2;
            f7 = f3;
            f8 = f4;
            canvas2 = canvas;
        }
        float f9 = this.d;
        if (f9 > 0.0f) {
            if (f9 < 1.0f) {
                canvas2.saveLayerAlpha(f5, f6, f7, f8, (int) (f9 * 255.0f));
            }
            Canvas canvas3 = canvas2;
            this.b.e(f5, f6, f7, f8, canvas3);
            if (this.d < 1.0f) {
                canvas3.restore();
            }
        }
    }

    @Override // g25
    public final int f() {
        return j().f();
    }

    @Override // g25
    public final int g() {
        return j().g();
    }

    @Override // g25
    public final boolean h() {
        return (i(this.a) == null || i(this.b) == null) ? false : true;
    }

    public final g25 j() {
        g25 i = i(this.a);
        g25 i2 = i(this.b);
        return i.f() <= i2.f() ? i : i2;
    }

    public final void k(float f) {
        if (this.d != f) {
            this.d = f;
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                hm0 hm0Var = (hm0) it.next();
                hm0Var.updateColors();
                hm0Var.invalidateSelf();
            }
        }
    }
}

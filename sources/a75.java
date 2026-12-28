// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class a75 implements u65, jn0, d65 {
    public final u65 a;
    public final u65 b;
    public final wg9 c = new wg9(0, false);
    public float d;

    public a75(u65 u65Var, u65 u65Var2) {
        this.a = u65Var;
        this.b = u65Var2;
    }

    public static d65 i(u65 u65Var) {
        if (u65Var instanceof d65) {
            d65 d65Var = (d65) u65Var;
            if (d65Var.h()) {
                return d65Var;
            }
        }
        return null;
    }

    @Override // d65
    public final int a() {
        return j().a();
    }

    @Override // jn0
    public final in0 b() {
        in0 in0Var = new in0(this, this, this);
        c(in0Var);
        return in0Var;
    }

    @Override // jn0
    public final void c(in0 in0Var) {
        this.c.add(in0Var);
    }

    @Override // d65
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

    @Override // d65
    public final int e() {
        return j().e();
    }

    @Override // d65
    public final int f() {
        return j().f();
    }

    @Override // d65
    public final boolean h() {
        return (i(this.a) == null || i(this.b) == null) ? false : true;
    }

    public final d65 j() {
        d65 i = i(this.a);
        d65 i2 = i(this.b);
        return i.e() <= i2.e() ? i : i2;
    }

    public final void k(float f) {
        if (this.d != f) {
            this.d = f;
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                in0 in0Var = (in0) it.next();
                in0Var.updateColors();
                in0Var.invalidateSelf();
            }
        }
    }

    @Override // u65
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        float f6;
        float f7;
        float f8;
        Canvas canvas2;
        if (this.d < 1.0f) {
            this.a.n(f, f2, f3, f4, canvas);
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
            this.b.n(f5, f6, f7, f8, canvas3);
            if (this.d < 1.0f) {
                canvas3.restore();
            }
        }
    }
}

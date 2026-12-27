// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bb5 implements va5, fo0, ea5 {
    public final va5 a;
    public final va5 b;
    public final cp9 c = new cp9(0, false);
    public float d;

    public bb5(va5 va5Var, va5 va5Var2) {
        this.a = va5Var;
        this.b = va5Var2;
    }

    public static ea5 j(va5 va5Var) {
        if (va5Var instanceof ea5) {
            ea5 ea5Var = (ea5) va5Var;
            if (ea5Var.i()) {
                return ea5Var;
            }
        }
        return null;
    }

    @Override // ea5
    public final int a() {
        return k().a();
    }

    @Override // fo0
    public final eo0 b() {
        eo0 eo0Var = new eo0(this, this, this);
        c(eo0Var);
        return eo0Var;
    }

    @Override // fo0
    public final void c(eo0 eo0Var) {
        this.c.add(eo0Var);
    }

    @Override // ea5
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
            j(this.a).d(f3, f4, i2, canvas2, rectF2);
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
            j(this.b).d(f3, f4, i3, canvas3, rectF3);
            if (this.d < 1.0f) {
                canvas3.restore();
            }
        }
    }

    @Override // ea5
    public final int f() {
        return k().f();
    }

    @Override // ea5
    public final int g() {
        return k().g();
    }

    @Override // va5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        float f6;
        float f7;
        float f8;
        Canvas canvas2;
        if (this.d < 1.0f) {
            this.a.h(f, f2, f3, f4, canvas);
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
            this.b.h(f5, f6, f7, f8, canvas3);
            if (this.d < 1.0f) {
                canvas3.restore();
            }
        }
    }

    @Override // ea5
    public final boolean i() {
        return (j(this.a) == null || j(this.b) == null) ? false : true;
    }

    public final ea5 k() {
        ea5 j = j(this.a);
        ea5 j2 = j(this.b);
        return j.f() <= j2.f() ? j : j2;
    }

    public final void l(float f) {
        if (this.d != f) {
            this.d = f;
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                eo0 eo0Var = (eo0) it.next();
                eo0Var.updateColors();
                eo0Var.invalidateSelf();
            }
        }
    }
}

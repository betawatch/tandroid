// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l25 implements f25, an0, o15 {
    public final f25 a;
    public final f25 b;
    public final l99 c = new l99(0, false);
    public float d;

    public l25(f25 f25Var, f25 f25Var2) {
        this.a = f25Var;
        this.b = f25Var2;
    }

    public static o15 j(f25 f25Var) {
        if (f25Var instanceof o15) {
            o15 o15Var = (o15) f25Var;
            if (o15Var.i()) {
                return o15Var;
            }
        }
        return null;
    }

    @Override // o15
    public final int a() {
        return k().a();
    }

    @Override // an0
    public final zm0 b() {
        zm0 zm0Var = new zm0(this, this, this);
        c(zm0Var);
        return zm0Var;
    }

    @Override // an0
    public final void c(zm0 zm0Var) {
        this.c.add(zm0Var);
    }

    @Override // o15
    public final void e(float f, float f2, int i, Canvas canvas, RectF rectF) {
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
            j(this.a).e(f3, f4, i2, canvas2, rectF2);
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
            j(this.b).e(f3, f4, i3, canvas3, rectF3);
            if (this.d < 1.0f) {
                canvas3.restore();
            }
        }
    }

    @Override // f25
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        float f6;
        float f7;
        float f8;
        Canvas canvas2;
        if (this.d < 1.0f) {
            this.a.f(f, f2, f3, f4, canvas);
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
            this.b.f(f5, f6, f7, f8, canvas3);
            if (this.d < 1.0f) {
                canvas3.restore();
            }
        }
    }

    @Override // o15
    public final int g() {
        return k().g();
    }

    @Override // o15
    public final int h() {
        return k().h();
    }

    @Override // o15
    public final boolean i() {
        return (j(this.a) == null || j(this.b) == null) ? false : true;
    }

    public final o15 k() {
        o15 j = j(this.a);
        o15 j2 = j(this.b);
        return j.g() <= j2.g() ? j : j2;
    }

    public final void l(float f) {
        if (this.d != f) {
            this.d = f;
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                zm0 zm0Var = (zm0) it.next();
                zm0Var.updateColors();
                zm0Var.invalidateSelf();
            }
        }
    }
}

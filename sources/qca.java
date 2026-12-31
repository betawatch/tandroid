// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qca {
    public final Paint[] a = new Paint[qp8.G(3).length];
    public wue b;
    public float c;
    public float d;
    public float e;
    public float f;

    public qca(wue wueVar) {
        int i = 0;
        while (true) {
            Paint[] paintArr = this.a;
            if (i >= paintArr.length) {
                this.b = wueVar;
                return;
            } else {
                paintArr[i] = new Paint(5);
                i++;
            }
        }
    }

    public final void a(Paint paint, float f) {
        oca M0 = ave.M0(this.b);
        float f2 = this.c;
        if (f2 <= 0.0f) {
            f2 = pm.q.x;
        }
        float f3 = f2;
        float f4 = this.d;
        if (f4 <= 0.0f) {
            f4 = pm.q.y;
        }
        float f5 = f4;
        float f6 = this.e;
        float f7 = this.f;
        f45 f45Var = M0.e;
        nca i = M0.i(1);
        if (!oca.d(i)) {
            i.c.d(paint, f3, f5, f6, f7, f);
            return;
        }
        f45Var.b(i.i);
        e45 e45Var = i.h;
        if (e45Var == null) {
            e45Var = f45.s;
        }
        f45Var.d = e45Var;
        M0.e.d(paint, f3, f5, f6, f7, f * i.k);
    }

    public final Paint b(float f, int i) {
        Paint paint = this.a[qp8.F(i)];
        oca M0 = ave.M0(this.b);
        float f2 = this.c;
        if (f2 <= 0.0f) {
            f2 = pm.q.x;
        }
        float f3 = f2;
        float f4 = this.d;
        if (f4 <= 0.0f) {
            f4 = pm.q.y;
        }
        M0.a(i, paint, f3, f4, this.e, this.f, f);
        return paint;
    }

    public final void c(float f, float f2, float f3, float f4) {
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }
}

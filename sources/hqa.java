// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hqa {
    public final Paint[] a = new Paint[g09.G(3).length];
    public bqd b;
    public float c;
    public float d;
    public float e;
    public float f;

    public hqa(bqd bqdVar) {
        int i = 0;
        while (true) {
            Paint[] paintArr = this.a;
            if (i >= paintArr.length) {
                this.b = bqdVar;
                return;
            } else {
                paintArr[i] = new Paint(5);
                i++;
            }
        }
    }

    public final void a(Paint paint, float f) {
        fqa M0 = fqd.M0(this.b);
        float f2 = this.c;
        if (f2 <= 0.0f) {
            f2 = an.q.x;
        }
        float f3 = f2;
        float f4 = this.d;
        if (f4 <= 0.0f) {
            f4 = an.q.y;
        }
        float f5 = f4;
        float f6 = this.e;
        float f7 = this.f;
        za5 za5Var = M0.e;
        eqa i = M0.i(1);
        if (!fqa.d(i)) {
            i.c.e(paint, f3, f5, f6, f7, f);
            return;
        }
        za5Var.b(i.i);
        ya5 ya5Var = i.h;
        if (ya5Var == null) {
            ya5Var = za5.s;
        }
        za5Var.d = ya5Var;
        M0.e.e(paint, f3, f5, f6, f7, f * i.k);
    }

    public final Paint b(float f, int i) {
        Paint paint = this.a[g09.F(i)];
        fqa M0 = fqd.M0(this.b);
        float f2 = this.c;
        if (f2 <= 0.0f) {
            f2 = an.q.x;
        }
        float f3 = f2;
        float f4 = this.d;
        if (f4 <= 0.0f) {
            f4 = an.q.y;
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

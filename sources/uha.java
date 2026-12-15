// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class uha {
    public final Paint[] a = new Paint[zs8.G(3).length];
    public rxb b;
    public float c;
    public float d;
    public float e;
    public float f;

    public uha(rxb rxbVar) {
        int i = 0;
        while (true) {
            Paint[] paintArr = this.a;
            if (i >= paintArr.length) {
                this.b = rxbVar;
                return;
            } else {
                paintArr[i] = new Paint(5);
                i++;
            }
        }
    }

    public final void a(Paint paint, float f) {
        sha L0 = vxb.L0(this.b);
        float f2 = this.c;
        if (f2 <= 0.0f) {
            f2 = bm.q.x;
        }
        float f3 = f2;
        float f4 = this.d;
        if (f4 <= 0.0f) {
            f4 = bm.q.y;
        }
        float f5 = f4;
        float f6 = this.e;
        float f7 = this.f;
        f55 f55Var = L0.e;
        rha i = L0.i(1);
        if (!sha.d(i)) {
            i.c.t(paint, f3, f5, f6, f7, f);
            return;
        }
        f55Var.c(i.i);
        e55 e55Var = i.h;
        if (e55Var == null) {
            e55Var = f55.x;
        }
        f55Var.d = e55Var;
        L0.e.t(paint, f3, f5, f6, f7, f * i.k);
    }

    public final Paint b(float f, int i) {
        Paint paint = this.a[zs8.F(i)];
        sha L0 = vxb.L0(this.b);
        float f2 = this.c;
        if (f2 <= 0.0f) {
            f2 = bm.q.x;
        }
        float f3 = f2;
        float f4 = this.d;
        if (f4 <= 0.0f) {
            f4 = bm.q.y;
        }
        L0.a(i, paint, f3, f4, this.e, this.f, f);
        return paint;
    }

    public final void c(float f, float f2, float f3, float f4) {
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }
}

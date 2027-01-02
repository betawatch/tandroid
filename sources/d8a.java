// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d8a {
    public final Paint[] a = new Paint[qm8.G(3).length];
    public ave b;
    public float c;
    public float d;
    public float e;
    public float f;

    public d8a(ave aveVar) {
        int i = 0;
        while (true) {
            Paint[] paintArr = this.a;
            if (i >= paintArr.length) {
                this.b = aveVar;
                return;
            } else {
                paintArr[i] = new Paint(5);
                i++;
            }
        }
    }

    public final void a(Paint paint, float f) {
        b8a M0 = eve.M0(this.b);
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
        j25 j25Var = M0.e;
        a8a i = M0.i(1);
        if (!b8a.d(i)) {
            i.c.d(paint, f3, f5, f6, f7, f);
            return;
        }
        j25Var.b(i.i);
        i25 i25Var = i.h;
        if (i25Var == null) {
            i25Var = j25.s;
        }
        j25Var.d = i25Var;
        M0.e.d(paint, f3, f5, f6, f7, f * i.k);
    }

    public final Paint b(float f, int i) {
        Paint paint = this.a[qm8.F(i)];
        b8a M0 = eve.M0(this.b);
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

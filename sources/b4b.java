// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b4b {
    public final int a;
    public final fe b;
    public final k45 c;
    public int d;
    public int e;
    public final tm f;
    public final tm g;
    public boolean h;
    public hd7 i;
    public int j;

    public b4b(View view) {
        fe feVar = new fe(view, (byte) 5);
        this.a = yhf.w0;
        this.b = feVar;
        q33 q33Var = q33.h;
        this.f = new tm(feVar, 350L, q33Var);
        this.g = new tm(feVar, 350L, q33Var);
        k45 k45Var = new k45();
        this.c = k45Var;
        k45Var.a = true;
        k45Var.b = true;
        b(false);
        float O = pm.O(2.0f);
        Paint paint = k45Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = fwe.b;
        tm tmVar = this.g;
        tm tmVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = eve.v0(null, eve.Qk, false);
                    n = eve.v0(null, eve.Rk, false);
                } else {
                    hd7 hd7Var = this.i;
                    if (hd7Var != null) {
                        m = hd7Var.m(eve.I.o());
                        n = this.i.n(eve.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    tmVar2.a(m, true);
                    tmVar.a(n, true);
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        int a = tmVar2.a(this.d, false);
        int a2 = tmVar.a(this.e, false);
        k45 k45Var = this.c;
        k45Var.d(a, a2, 0, 0);
        k45Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return k45Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = fwe.b;
        d(eve.v0(null, eve.Qk, false), eve.v0(null, eve.Rk, false), z);
    }

    public final void c(hd7 hd7Var, boolean z) {
        this.i = hd7Var;
        this.j = fwe.b;
        if (hd7Var == null) {
            b(z);
        } else {
            this.h = false;
            d(hd7Var.m(eve.I.o()), hd7Var.n(eve.I.o()), z);
        }
    }

    public final void d(int i, int i2, boolean z) {
        this.d = i;
        this.e = i2;
        if (!z) {
            this.f.a(i, true);
            this.g.a(i2, true);
        }
        fe feVar = this.b;
        if (feVar != null) {
            feVar.run();
        }
    }
}

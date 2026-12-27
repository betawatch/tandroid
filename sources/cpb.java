// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cpb {
    public final int a;
    public final he b;
    public final cd5 c;
    public int d;
    public int e;
    public final en f;
    public final en g;
    public boolean h;
    public mp7 i;
    public int j;

    public cpb(View view) {
        he heVar = new he(view, (byte) 5);
        this.a = aee.w0;
        this.b = heVar;
        c93 c93Var = c93.h;
        this.f = new en(heVar, 350L, c93Var);
        this.g = new en(heVar, 350L, c93Var);
        cd5 cd5Var = new cd5();
        this.c = cd5Var;
        cd5Var.a = true;
        cd5Var.b = true;
        b(false);
        float O = an.O(2.0f);
        Paint paint = cd5Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = hrd.b;
        en enVar = this.g;
        en enVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = fqd.v0(null, fqd.Qk, false);
                    n = fqd.v0(null, fqd.Rk, false);
                } else {
                    mp7 mp7Var = this.i;
                    if (mp7Var != null) {
                        m = mp7Var.m(fqd.I.o());
                        n = this.i.n(fqd.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    enVar2.a(m, true);
                    enVar.a(n, true);
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        int a = enVar2.a(this.d, false);
        int a2 = enVar.a(this.e, false);
        cd5 cd5Var = this.c;
        cd5Var.d(a, a2, 0, 0);
        cd5Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return cd5Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = hrd.b;
        d(fqd.v0(null, fqd.Qk, false), fqd.v0(null, fqd.Rk, false), z);
    }

    public final void c(mp7 mp7Var, boolean z) {
        this.i = mp7Var;
        this.j = hrd.b;
        if (mp7Var == null) {
            b(z);
        } else {
            this.h = false;
            d(mp7Var.m(fqd.I.o()), mp7Var.n(fqd.I.o()), z);
        }
    }

    public final void d(int i, int i2, boolean z) {
        this.d = i;
        this.e = i2;
        if (!z) {
            this.f.a(i, true);
            this.g.a(i2, true);
        }
        he heVar = this.b;
        if (heVar != null) {
            heVar.run();
        }
    }
}

// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class hxa extends ob6 {
    public final f73 r;
    public int s;
    public float t;

    public hxa(Context context) {
        super(context);
        this.r = f73.f;
        this.t = 1.0f;
    }

    @Override // ob6, ah9
    public final void g(View view, zg9 zg9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            zg9Var.b(-j, -k, m, this.r);
        }
        bm.g3(new gxa(this, (byte) 0), Math.max(0, m));
    }

    @Override // ob6
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // ob6
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // ob6
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), rv7.f2) * this.t);
    }

    @Override // ob6
    public final void q(zg9 zg9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            zg9Var.d = this.a;
            h();
            return;
        }
        ah9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        zg9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}

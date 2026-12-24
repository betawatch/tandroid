// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class c7b extends ei6 {
    public final m93 r;
    public int s;
    public float t;

    public c7b(Context context) {
        super(context);
        this.r = m93.f;
        this.t = 1.0f;
    }

    @Override // ei6, rp9
    public final void g(View view, qp9 qp9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            qp9Var.b(-j, -k, m, this.r);
        }
        cn.h3(new hz6((Object) this, (byte) 29), Math.max(0, m));
    }

    @Override // ei6
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // ei6
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // ei6
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), j38.f2) * this.t);
    }

    @Override // ei6
    public final void q(qp9 qp9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            qp9Var.d = this.a;
            h();
            return;
        }
        rp9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        qp9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}

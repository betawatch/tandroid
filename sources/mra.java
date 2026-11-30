// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class mra extends f76 {
    public final v43 r;
    public int s;
    public float t;

    public mra(Context context) {
        super(context);
        this.r = v43.f;
        this.t = 1.0f;
    }

    @Override // f76, qb9
    public final void g(View view, pb9 pb9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            pb9Var.b(-j, -k, m, this.r);
        }
        hl.e3(new zi6((Object) this, (byte) 28), Math.max(0, m));
    }

    @Override // f76
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // f76
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // f76
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), lq7.f2) * this.t);
    }

    @Override // f76
    public final void q(pb9 pb9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            pb9Var.d = this.a;
            h();
            return;
        }
        qb9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        pb9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}

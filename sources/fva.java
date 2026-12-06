// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class fva extends m96 {
    public final n63 r;
    public int s;
    public float t;

    public fva(Context context) {
        super(context);
        this.r = n63.f;
        this.t = 1.0f;
    }

    @Override // m96, af9
    public final void g(View view, ze9 ze9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            ze9Var.b(-j, -k, m, this.r);
        }
        ul.f3(new eva(this, (byte) 0), Math.max(0, m));
    }

    @Override // m96
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // m96
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // m96
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), yt7.f2) * this.t);
    }

    @Override // m96
    public final void q(ze9 ze9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            ze9Var.d = this.a;
            h();
            return;
        }
        af9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        ze9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}

// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class g5b extends vg6 {
    public final i83 r;
    public int s;
    public float t;

    public g5b(Context context) {
        super(context);
        this.r = i83.f;
        this.t = 1.0f;
    }

    @Override // vg6, yn9
    public final void g(View view, xn9 xn9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            xn9Var.b(-j, -k, m, this.r);
        }
        cm.g3(new f5b(this, (byte) 0), Math.max(0, m));
    }

    @Override // vg6
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // vg6
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // vg6
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), v18.f2) * this.t);
    }

    @Override // vg6
    public final void q(xn9 xn9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            xn9Var.d = this.a;
            h();
            return;
        }
        yn9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        xn9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}

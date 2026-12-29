// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class oxa extends yb6 {
    public final i63 r;
    public int s;
    public float t;

    public oxa(Context context) {
        super(context);
        this.r = i63.f;
        this.t = 1.0f;
    }

    @Override // yb6, yh9
    public final void g(View view, xh9 xh9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            xh9Var.b(-j, -k, m, this.r);
        }
        nm.i3(new uua(this, (byte) 2), Math.max(0, m));
    }

    @Override // yb6
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // yb6
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // yb6
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), ex7.f2) * this.t);
    }

    @Override // yb6
    public final void q(xh9 xh9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            xh9Var.d = this.a;
            h();
            return;
        }
        yh9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        xh9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}

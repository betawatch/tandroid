// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class ixa extends pb6 {
    public final f73 r;
    public int s;
    public float t;

    public ixa(Context context) {
        super(context);
        this.r = f73.f;
        this.t = 1.0f;
    }

    @Override // pb6, bh9
    public final void g(View view, ah9 ah9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            ah9Var.b(-j, -k, m, this.r);
        }
        bm.g3(new hxa(this, (byte) 0), Math.max(0, m));
    }

    @Override // pb6
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // pb6
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // pb6
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), sv7.f2) * this.t);
    }

    @Override // pb6
    public final void q(ah9 ah9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            ah9Var.d = this.a;
            h();
            return;
        }
        bh9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        ah9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}

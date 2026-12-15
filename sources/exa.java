// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class exa extends mb6 {
    public final f73 r;
    public int s;
    public float t;

    public exa(Context context) {
        super(context);
        this.r = f73.f;
        this.t = 1.0f;
    }

    @Override // mb6, xg9
    public final void g(View view, wg9 wg9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            wg9Var.b(-j, -k, m, this.r);
        }
        bm.g3(new dxa(this, (byte) 0), Math.max(0, m));
    }

    @Override // mb6
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // mb6
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // mb6
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), ov7.f2) * this.t);
    }

    @Override // mb6
    public final void q(wg9 wg9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            wg9Var.d = this.a;
            h();
            return;
        }
        xg9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        wg9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}

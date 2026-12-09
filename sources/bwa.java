// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class bwa extends sa6 {
    public final t63 r;
    public int s;
    public float t;

    public bwa(Context context) {
        super(context);
        this.r = t63.f;
        this.t = 1.0f;
    }

    @Override // sa6, eg9
    public final void g(View view, dg9 dg9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            dg9Var.b(-j, -k, m, this.r);
        }
        bm.g3(new mta(this, (byte) 1), Math.max(0, m));
    }

    @Override // sa6
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // sa6
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // sa6
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), dv7.f2) * this.t);
    }

    @Override // sa6
    public final void q(dg9 dg9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            dg9Var.d = this.a;
            h();
            return;
        }
        eg9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        dg9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}

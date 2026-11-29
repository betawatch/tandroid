// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class nqa extends w66 {
    public final r53 r;
    public int s;
    public float t;

    public nqa(Context context) {
        super(context);
        this.r = r53.f;
        this.t = 1.0f;
    }

    @Override // w66, ta9
    public final void g(View view, sa9 sa9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            sa9Var.b(-j, -k, m, this.r);
        }
        hm.d3(new qi6((Object) this, (byte) 28), Math.max(0, m));
    }

    @Override // w66
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // w66
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // w66
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), op7.f2) * this.t);
    }

    @Override // w66
    public final void q(sa9 sa9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            sa9Var.d = this.a;
            h();
            return;
        }
        ta9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        sa9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}

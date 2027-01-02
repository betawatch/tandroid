// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class ama extends i66 {
    public final q33 r;
    public int s;
    public float t;

    public ama(Context context) {
        super(context);
        this.r = q33.f;
        this.t = 1.0f;
    }

    @Override // i66, v89
    public final void g(View view, u89 u89Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            u89Var.b(-j, -k, m, this.r);
        }
        pm.i3(new hja(this, (byte) 2), Math.max(0, m));
    }

    @Override // i66
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // i66
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // i66
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), jq7.f2) * this.t);
    }

    @Override // i66
    public final void q(u89 u89Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            u89Var.d = this.a;
            h();
            return;
        }
        v89.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        u89Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}

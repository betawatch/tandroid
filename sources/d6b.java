// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class d6b extends ci6 {
    public final k93 r;
    public int s;
    public float t;

    public d6b(Context context) {
        super(context);
        this.r = k93.f;
        this.t = 1.0f;
    }

    @Override // ci6, ro9
    public final void g(View view, qo9 qo9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            qo9Var.b(-j, -k, m, this.r);
        }
        cn.h3(new sy6((Object) this, (byte) 29), Math.max(0, m));
    }

    @Override // ci6
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // ci6
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // ci6
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), v28.f2) * this.t);
    }

    @Override // ci6
    public final void q(qo9 qo9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            qo9Var.d = this.a;
            h();
            return;
        }
        ro9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        qo9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}

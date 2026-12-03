// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class kta extends x86 {
    public final k63 r;
    public int s;
    public float t;

    public kta(Context context) {
        super(context);
        this.r = k63.f;
        this.t = 1.0f;
    }

    @Override // x86, ld9
    public final void g(View view, kd9 kd9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            kd9Var.b(-j, -k, m, this.r);
        }
        pl.f3(new sk6((Object) this, (byte) 28), Math.max(0, m));
    }

    @Override // x86
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // x86
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // x86
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), es7.f2) * this.t);
    }

    @Override // x86
    public final void q(kd9 kd9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            kd9Var.d = this.a;
            h();
            return;
        }
        ld9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        kd9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}

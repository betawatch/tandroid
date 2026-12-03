// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class jta extends v86 {
    public final j63 r;
    public int s;
    public float t;

    public jta(Context context) {
        super(context);
        this.r = j63.f;
        this.t = 1.0f;
    }

    @Override // v86, kd9
    public final void g(View view, jd9 jd9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            jd9Var.b(-j, -k, m, this.r);
        }
        ol.e3(new qk6((Object) this, (byte) 28), Math.max(0, m));
    }

    @Override // v86
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // v86
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // v86
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), ds7.f2) * this.t);
    }

    @Override // v86
    public final void q(jd9 jd9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            jd9Var.d = this.a;
            h();
            return;
        }
        kd9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        jd9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}

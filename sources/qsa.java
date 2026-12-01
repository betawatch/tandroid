// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class qsa extends c86 {
    public final q53 r;
    public int s;
    public float t;

    public qsa(Context context) {
        super(context);
        this.r = q53.f;
        this.t = 1.0f;
    }

    @Override // c86, uc9
    public final void g(View view, tc9 tc9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            tc9Var.b(-j, -k, m, this.r);
        }
        gl.e3(new xj6((Object) this, (byte) 28), Math.max(0, m));
    }

    @Override // c86
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // c86
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // c86
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), nr7.f2) * this.t);
    }

    @Override // c86
    public final void q(tc9 tc9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            tc9Var.d = this.a;
            h();
            return;
        }
        uc9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        tc9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}

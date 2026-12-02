// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class rsa extends b86 {
    public final q53 r;
    public int s;
    public float t;

    public rsa(Context context) {
        super(context);
        this.r = q53.f;
        this.t = 1.0f;
    }

    @Override // b86, vc9
    public final void g(View view, uc9 uc9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            uc9Var.b(-j, -k, m, this.r);
        }
        gl.e3(new wj6((Object) this, (byte) 28), Math.max(0, m));
    }

    @Override // b86
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // b86
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // b86
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), or7.f2) * this.t);
    }

    @Override // b86
    public final void q(uc9 uc9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            uc9Var.d = this.a;
            h();
            return;
        }
        vc9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        uc9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}

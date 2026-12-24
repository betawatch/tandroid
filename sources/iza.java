// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class iza extends dc6 {
    public final a73 r;
    public int s;
    public float t;

    public iza(Context context) {
        super(context);
        this.r = a73.f;
        this.t = 1.0f;
    }

    @Override // dc6, yi9
    public final void g(View view, xi9 xi9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            xi9Var.b(-j, -k, m, this.r);
        }
        bm.h3(new ft6((Object) this, (byte) 29), Math.max(0, m));
    }

    @Override // dc6
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // dc6
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // dc6
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), xw7.f2) * this.t);
    }

    @Override // dc6
    public final void q(xi9 xi9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            xi9Var.d = this.a;
            h();
            return;
        }
        yi9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        xi9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}

// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class kxa extends rb6 {
    public final f73 r;
    public int s;
    public float t;

    public kxa(Context context) {
        super(context);
        this.r = f73.f;
        this.t = 1.0f;
    }

    @Override // rb6, dh9
    public final void g(View view, ch9 ch9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            ch9Var.b(-j, -k, m, this.r);
        }
        bm.g3(new jxa(this, (byte) 0), Math.max(0, m));
    }

    @Override // rb6
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // rb6
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // rb6
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), uv7.f2) * this.t);
    }

    @Override // rb6
    public final void q(ch9 ch9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            ch9Var.d = this.a;
            h();
            return;
        }
        dh9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        ch9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}

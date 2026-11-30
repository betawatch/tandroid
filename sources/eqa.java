// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class eqa extends b66 {
    public final t43 r;
    public int s;
    public float t;

    public eqa(Context context) {
        super(context);
        this.r = t43.f;
        this.t = 1.0f;
    }

    @Override // b66, ja9
    public final void g(View view, ia9 ia9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            ia9Var.b(-j, -k, m, this.r);
        }
        gl.e3(new uh6((Object) this, (byte) 28), Math.max(0, m));
    }

    @Override // b66
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // b66
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // b66
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), ep7.f2) * this.t);
    }

    @Override // b66
    public final void q(ia9 ia9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            ia9Var.d = this.a;
            h();
            return;
        }
        ja9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        ia9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}

// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k03 implements lt4, lw7 {
    public final /* synthetic */ p03 a;

    public /* synthetic */ k03(p03 p03Var) {
        this.a = p03Var;
    }

    @Override // lt4
    public final void a(int i) {
        int min = Math.min(i, pl.M(144.0f));
        if (i > 0) {
            min -= pl.M(8.0f);
        }
        p03 p03Var = this.a;
        if (p03Var.c2 != min) {
            p03Var.c2 = min;
            p03Var.O1.a(min);
            p03Var.Y1.postOnAnimation(new ce2(p03Var, (byte) 20));
        }
    }

    @Override // lw7
    public final d9d p0(View view, d9d d9dVar) {
        WindowInsets g = d9dVar.g();
        p03 p03Var = this.a;
        p03Var.m0(g);
        p03Var.P1.a(d9dVar.a.f(8).d > 0, true);
        return d9d.b;
    }
}

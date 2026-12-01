// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class u0a implements View.OnClickListener {
    public final /* synthetic */ zx0 a;

    public u0a(zx0 zx0Var) {
        this.a = zx0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        v0a v0aVar = (v0a) this.a.d;
        for (int i = 0; i < v0aVar.e.size(); i++) {
            z77 z77Var = (z77) v0aVar.e.get(i);
            boolean z = v0aVar.I;
            int i2 = dgc.t0;
            if (z) {
                ud4.H(k5.a(i2).a).g(z77Var.F0());
            } else {
                ud4.H(k5.a(i2).a).Z(z77Var.F0(), z77Var, 0, 0);
                sr3.q(v0aVar.d).y();
            }
        }
        v0aVar.d(true);
    }
}

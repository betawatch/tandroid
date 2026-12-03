// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class j1a implements View.OnClickListener {
    public final /* synthetic */ ly0 a;

    public j1a(ly0 ly0Var) {
        this.a = ly0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        k1a k1aVar = (k1a) this.a.d;
        for (int i = 0; i < k1aVar.e.size(); i++) {
            s87 s87Var = (s87) k1aVar.e.get(i);
            boolean z = k1aVar.I;
            int i2 = xgc.t0;
            if (z) {
                pe4.H(k5.a(i2).a).g(s87Var.F0());
            } else {
                pe4.H(k5.a(i2).a).Z(s87Var.F0(), s87Var, 0, 0);
                ms3.q(k1aVar.d).y();
            }
        }
        k1aVar.d(true);
    }
}

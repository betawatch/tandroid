// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class k1a implements View.OnClickListener {
    public final /* synthetic */ my0 a;

    public k1a(my0 my0Var) {
        this.a = my0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        l1a l1aVar = (l1a) this.a.d;
        for (int i = 0; i < l1aVar.e.size(); i++) {
            u87 u87Var = (u87) l1aVar.e.get(i);
            boolean z = l1aVar.I;
            int i2 = ygc.t0;
            if (z) {
                qe4.H(k5.a(i2).a).g(u87Var.F0());
            } else {
                qe4.H(k5.a(i2).a).Z(u87Var.F0(), u87Var, 0, 0);
                ns3.q(l1aVar.d).y();
            }
        }
        l1aVar.d(true);
    }
}

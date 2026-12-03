// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class k1a implements View.OnClickListener {
    public final /* synthetic */ ly0 a;

    public k1a(ly0 ly0Var) {
        this.a = ly0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        l1a l1aVar = (l1a) this.a.d;
        for (int i = 0; i < l1aVar.e.size(); i++) {
            t87 t87Var = (t87) l1aVar.e.get(i);
            boolean z = l1aVar.I;
            int i2 = ygc.t0;
            if (z) {
                qe4.H(k5.a(i2).a).g(t87Var.F0());
            } else {
                qe4.H(k5.a(i2).a).Z(t87Var.F0(), t87Var, 0, 0);
                ms3.q(l1aVar.d).y();
            }
        }
        l1aVar.d(true);
    }
}

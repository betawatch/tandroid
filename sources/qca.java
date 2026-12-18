// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qca implements View.OnClickListener {
    public final /* synthetic */ kz0 a;

    public qca(kz0 kz0Var) {
        this.a = kz0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        rca rcaVar = (rca) this.a.d;
        for (int i = 0; i < rcaVar.e.size(); i++) {
            ug7 ug7Var = (ug7) rcaVar.e.get(i);
            boolean z = rcaVar.L;
            int i2 = ztc.w0;
            if (z) {
                kj4.H(k5.a(i2).a).g(ug7Var.F0());
            } else {
                kj4.H(k5.a(i2).a).Z(ug7Var.F0(), ug7Var, 0, 0);
                bw3.q(rcaVar.d).y();
            }
        }
        rcaVar.d(true);
    }
}

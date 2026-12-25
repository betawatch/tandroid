// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fda implements View.OnClickListener {
    public final /* synthetic */ i01 a;

    public fda(i01 i01Var) {
        this.a = i01Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        gda gdaVar = (gda) this.a.d;
        for (int i = 0; i < gdaVar.e.size(); i++) {
            qh7 qh7Var = (qh7) gdaVar.e.get(i);
            boolean z = gdaVar.L;
            int i2 = yuc.w0;
            if (z) {
                mk4.I(k5.a(i2).a).g(qh7Var.I0());
            } else {
                mk4.I(k5.a(i2).a).a0(qh7Var.I0(), qh7Var, 0, 0);
                gx3.q(gdaVar.d).y();
            }
        }
        gdaVar.d(true);
    }
}

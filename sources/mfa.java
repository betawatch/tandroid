// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mfa implements a78, we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfa b;

    public /* synthetic */ mfa(qfa qfaVar, byte b) {
        this.a = b;
        this.b = qfaVar;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        qfa qfaVar = this.b;
        switch (b) {
            case 1:
                ef efVar2 = qfaVar.h0;
                if (efVar2 != null) {
                    efVar2.dismiss();
                    break;
                }
                break;
            default:
                ef efVar3 = qfaVar.h0;
                if (efVar3 != null) {
                    efVar3.dismiss();
                    qfaVar.h0 = null;
                }
                qfaVar.dismiss();
                break;
        }
    }

    @Override // a78
    public final ipd z1(View view, ipd ipdVar) {
        x26 J0 = cn.J0(ipdVar, false);
        qfa qfaVar = this.b;
        qfaVar.e = J0;
        qfaVar.c.setPadding(J0.a, J0.b, J0.c, J0.d);
        qfaVar.b.requestLayout();
        return ipd.b;
    }
}

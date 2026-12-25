// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class cbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndb b;
    public final /* synthetic */ wx1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ cbb(ndb ndbVar, wx1 wx1Var, long j, byte b) {
        this.a = b;
        this.b = ndbVar;
        this.c = wx1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        wx1 wx1Var = this.c;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                u51 I = b61.b0(wx1Var).I(R.raw.forward, uo6.M0(2131749763, null), cn.W2(uo6.a0(null, null, 2131749764, ndbVar.r1(), im3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                u51 I2 = b61.b0(wx1Var).I(R.raw.forward, uo6.M0(2131749763, null), cn.W2(uo6.a0(null, null, 2131749764, ndbVar.r1(), im3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}

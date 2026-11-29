// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sxa b;
    public final /* synthetic */ zv1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ gva(sxa sxaVar, zv1 zv1Var, long j, byte b) {
        this.a = b;
        this.b = sxaVar;
        this.c = zv1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        zv1 zv1Var = this.c;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                v31 I = d41.b0(zv1Var).I(R.raw.forward, nd6.M0(2131749811, null), hm.S2(nd6.a0(null, null, 2131749812, sxaVar.t1(), fh3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                v31 I2 = d41.b0(zv1Var).I(R.raw.forward, nd6.M0(2131749811, null), hm.S2(nd6.a0(null, null, 2131749812, sxaVar.t1(), fh3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}

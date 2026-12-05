// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d2b b;
    public final /* synthetic */ bw1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ tza(d2b d2bVar, bw1 bw1Var, long j, byte b) {
        this.a = b;
        this.b = d2bVar;
        this.c = bw1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        bw1 bw1Var = this.c;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                u31 I = c41.b0(bw1Var).I(R.raw.forward, ag6.M0(2131749835, null), pl.U2(ag6.a0(null, null, 2131749836, d2bVar.n1(), uh3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                u31 I2 = c41.b0(bw1Var).I(R.raw.forward, ag6.M0(2131749835, null), pl.U2(ag6.a0(null, null, 2131749836, d2bVar.n1(), uh3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}

// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;
    public final /* synthetic */ cw1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ dya(q0b q0bVar, cw1 cw1Var, long j, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = cw1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        cw1 cw1Var = this.c;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                u31 I = c41.b0(cw1Var).I(R.raw.forward, qf6.M0(2131749835, null), pl.U2(qf6.a0(null, null, 2131749836, q0bVar.n1(), vh3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                u31 I2 = c41.b0(cw1Var).I(R.raw.forward, qf6.M0(2131749835, null), pl.U2(qf6.a0(null, null, 2131749836, q0bVar.n1(), vh3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}

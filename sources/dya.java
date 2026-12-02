// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;
    public final /* synthetic */ bw1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ dya(q0b q0bVar, bw1 bw1Var, long j, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = bw1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        bw1 bw1Var = this.c;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                t31 I = b41.b0(bw1Var).I(R.raw.forward, pf6.M0(2131749835, null), ol.T2(pf6.a0(null, null, 2131749836, q0bVar.n1(), uh3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                t31 I2 = b41.b0(bw1Var).I(R.raw.forward, pf6.M0(2131749835, null), ol.T2(pf6.a0(null, null, 2131749836, q0bVar.n1(), uh3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}

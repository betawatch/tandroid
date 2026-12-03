// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0b b;
    public final /* synthetic */ bw1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ cya(p0b p0bVar, bw1 bw1Var, long j, byte b) {
        this.a = b;
        this.b = p0bVar;
        this.c = bw1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        bw1 bw1Var = this.c;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                t31 I = b41.b0(bw1Var).I(R.raw.forward, of6.M0(2131749835, null), ol.T2(of6.a0(null, null, 2131749836, p0bVar.n1(), uh3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                t31 I2 = b41.b0(bw1Var).I(R.raw.forward, of6.M0(2131749835, null), ol.T2(of6.a0(null, null, 2131749836, p0bVar.n1(), uh3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}

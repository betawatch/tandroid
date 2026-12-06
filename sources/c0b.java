// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class c0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m2b b;
    public final /* synthetic */ gw1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ c0b(m2b m2bVar, gw1 gw1Var, long j, byte b) {
        this.a = b;
        this.b = m2bVar;
        this.c = gw1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        gw1 gw1Var = this.c;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                z31 I = h41.b0(gw1Var).I(R.raw.forward, fg6.M0(2131749836, null), ul.U2(fg6.a0(null, null, 2131749837, m2bVar.n1(), ai3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                z31 I2 = h41.b0(gw1Var).I(R.raw.forward, fg6.M0(2131749836, null), ul.U2(fg6.a0(null, null, 2131749837, m2bVar.n1(), ai3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}

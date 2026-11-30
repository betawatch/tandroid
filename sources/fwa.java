// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sya b;
    public final /* synthetic */ cv1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ fwa(sya syaVar, cv1 cv1Var, long j, byte b) {
        this.a = b;
        this.b = syaVar;
        this.c = cv1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        cv1 cv1Var = this.c;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                w21 I = e31.b0(cv1Var).I(R.raw.forward, xd6.M0(2131749835, null), hl.T2(xd6.a0(null, null, 2131749836, syaVar.t1(), ig3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                w21 I2 = e31.b0(cv1Var).I(R.raw.forward, xd6.M0(2131749835, null), hl.T2(xd6.a0(null, null, 2131749836, syaVar.t1(), ig3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}

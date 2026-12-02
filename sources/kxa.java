// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xza b;
    public final /* synthetic */ ov1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ kxa(xza xzaVar, ov1 ov1Var, long j, byte b) {
        this.a = b;
        this.b = xzaVar;
        this.c = ov1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ov1 ov1Var = this.c;
        xza xzaVar = this.b;
        switch (b) {
            case 0:
                h31 I = p31.b0(ov1Var).I(R.raw.forward, ue6.M0(2131749835, null), gl.T2(ue6.a0(null, null, 2131749836, xzaVar.n1(), bh3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                h31 I2 = p31.b0(ov1Var).I(R.raw.forward, ue6.M0(2131749835, null), gl.T2(ue6.a0(null, null, 2131749836, xzaVar.n1(), bh3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}

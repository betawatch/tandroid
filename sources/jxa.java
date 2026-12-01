// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wza b;
    public final /* synthetic */ ov1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ jxa(wza wzaVar, ov1 ov1Var, long j, byte b) {
        this.a = b;
        this.b = wzaVar;
        this.c = ov1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ov1 ov1Var = this.c;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                h31 I = p31.b0(ov1Var).I(R.raw.forward, ve6.M0(2131749835, null), gl.T2(ve6.a0(null, null, 2131749836, wzaVar.n1(), bh3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                h31 I2 = p31.b0(ov1Var).I(R.raw.forward, ve6.M0(2131749835, null), gl.T2(ve6.a0(null, null, 2131749836, wzaVar.n1(), bh3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}

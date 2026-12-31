// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class sva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zxa b;
    public final /* synthetic */ wu1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ sva(zxa zxaVar, wu1 wu1Var, long j, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = wu1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        wu1 wu1Var = this.c;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                c41 I = j41.b0(wu1Var).I(R.raw.forward, rf6.M0(2131749763, null), pm.X2(rf6.a0(null, null, 2131749764, zxaVar.s1(), nth.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                c41 I2 = j41.b0(wu1Var).I(R.raw.forward, rf6.M0(2131749763, null), pm.X2(rf6.a0(null, null, 2131749764, zxaVar.s1(), nth.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}

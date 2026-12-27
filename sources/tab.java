// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdb b;
    public final /* synthetic */ qx1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ tab(hdb hdbVar, qx1 qx1Var, long j, byte b) {
        this.a = b;
        this.b = hdbVar;
        this.c = qx1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        qx1 qx1Var = this.c;
        hdb hdbVar = this.b;
        switch (b) {
            case 0:
                p51 I = w51.b0(qx1Var).I(R.raw.forward, oo6.M0(2131749763, null), an.X2(oo6.a0(null, null, 2131749764, hdbVar.r1(), cm3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                p51 I2 = w51.b0(qx1Var).I(R.raw.forward, oo6.M0(2131749763, null), an.X2(oo6.a0(null, null, 2131749764, hdbVar.r1(), cm3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}

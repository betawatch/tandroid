// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ geb b;
    public final /* synthetic */ rx1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ tbb(geb gebVar, rx1 rx1Var, long j, byte b) {
        this.a = b;
        this.b = gebVar;
        this.c = rx1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        rx1 rx1Var = this.c;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                q51 I = x51.b0(rx1Var).I(R.raw.forward, qo6.M0(2131749763, null), an.X2(qo6.a0(null, null, 2131749764, gebVar.r1(), dm3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                q51 I2 = x51.b0(rx1Var).I(R.raw.forward, qo6.M0(2131749763, null), an.X2(qo6.a0(null, null, 2131749764, gebVar.r1(), dm3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}

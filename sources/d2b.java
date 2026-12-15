// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t4b b;
    public final /* synthetic */ gw1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ d2b(t4b t4bVar, gw1 gw1Var, long j, byte b) {
        this.a = b;
        this.b = t4bVar;
        this.c = gw1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        gw1 gw1Var = this.c;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                e41 I = m41.b0(gw1Var).I(R.raw.forward, ii6.M0(2131749834, null), bm.V2(ii6.a0(null, null, 2131749835, t4bVar.o1(), si3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                e41 I2 = m41.b0(gw1Var).I(R.raw.forward, ii6.M0(2131749834, null), bm.V2(ii6.a0(null, null, 2131749835, t4bVar.o1(), si3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}

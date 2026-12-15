// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s4b b;
    public final /* synthetic */ gw1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ c2b(s4b s4bVar, gw1 gw1Var, long j, byte b) {
        this.a = b;
        this.b = s4bVar;
        this.c = gw1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        gw1 gw1Var = this.c;
        s4b s4bVar = this.b;
        switch (b) {
            case 0:
                e41 I = m41.b0(gw1Var).I(R.raw.forward, hi6.M0(2131749834, null), bm.V2(hi6.a0(null, null, 2131749835, s4bVar.o1(), si3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                e41 I2 = m41.b0(gw1Var).I(R.raw.forward, hi6.M0(2131749834, null), bm.V2(hi6.a0(null, null, 2131749835, s4bVar.o1(), si3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}

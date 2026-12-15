// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;
    public final /* synthetic */ gw1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ f2b(v4b v4bVar, gw1 gw1Var, long j, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = gw1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        gw1 gw1Var = this.c;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                e41 I = m41.b0(gw1Var).I(R.raw.forward, ki6.M0(2131749834, null), bm.V2(ki6.a0(null, null, 2131749835, v4bVar.o1(), si3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                e41 I2 = m41.b0(gw1Var).I(R.raw.forward, ki6.M0(2131749834, null), bm.V2(ki6.a0(null, null, 2131749835, v4bVar.o1(), si3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}

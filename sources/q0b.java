// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class q0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d3b b;
    public final /* synthetic */ hw1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ q0b(d3b d3bVar, hw1 hw1Var, long j, byte b) {
        this.a = b;
        this.b = d3bVar;
        this.c = hw1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        hw1 hw1Var = this.c;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                e41 I = m41.b0(hw1Var).I(R.raw.forward, jh6.M0(2131749838, null), am.V2(jh6.a0(null, null, 2131749839, d3bVar.o1(), fi3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                e41 I2 = m41.b0(hw1Var).I(R.raw.forward, jh6.M0(2131749838, null), am.V2(jh6.a0(null, null, 2131749839, d3bVar.o1(), fi3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}

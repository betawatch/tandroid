// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class q0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c3b b;
    public final /* synthetic */ yv1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ q0b(c3b c3bVar, yv1 yv1Var, long j, byte b) {
        this.a = b;
        this.b = c3bVar;
        this.c = yv1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        yv1 yv1Var = this.c;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                n41 I = u41.b0(yv1Var).I(R.raw.forward, ki6.M0(2131749763, null), nm.X2(ki6.a0(null, null, 2131749764, c3bVar.r1(), fj3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                n41 I2 = u41.b0(yv1Var).I(R.raw.forward, ki6.M0(2131749763, null), nm.X2(ki6.a0(null, null, 2131749764, c3bVar.r1(), fj3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}

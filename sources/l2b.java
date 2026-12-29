// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class l2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;
    public final /* synthetic */ yv1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ l2b(v4b v4bVar, yv1 yv1Var, long j, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = yv1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        yv1 yv1Var = this.c;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                o41 I = v41.b0(yv1Var).I(R.raw.forward, fj6.M0(2131749763, null), nm.X2(fj6.a0(null, null, 2131749764, v4bVar.r1(), gj3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                o41 I2 = v41.b0(yv1Var).I(R.raw.forward, fj6.M0(2131749763, null), nm.X2(fj6.a0(null, null, 2131749764, v4bVar.r1(), gj3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}

// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o6b b;
    public final /* synthetic */ zv1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ e4b(o6b o6bVar, zv1 zv1Var, long j, byte b) {
        this.a = b;
        this.b = o6bVar;
        this.c = zv1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        zv1 zv1Var = this.c;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                b41 I = j41.b0(zv1Var).I(R.raw.forward, wi6.M0(2131749797, null), bm.W2(wi6.a0(null, null, 2131749798, o6bVar.r1(), qi3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                b41 I2 = j41.b0(zv1Var).I(R.raw.forward, wi6.M0(2131749797, null), bm.W2(wi6.a0(null, null, 2131749798, o6bVar.r1(), qi3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}

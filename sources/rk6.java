// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class rk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ rk6(yk6 yk6Var, int i, byte b) {
        this.a = b;
        this.b = yk6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yk6 yk6Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new rk6(yk6Var, i, (byte) 1));
                break;
            case 1:
                yk6Var.z(i);
                break;
            default:
                yk6Var.f.f[i].E(1.0f);
                break;
        }
    }
}

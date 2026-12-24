// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj4 b;

    public /* synthetic */ mi4(kj4 kj4Var, byte b) {
        this.a = b;
        this.b = kj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kj4 kj4Var = this.b;
        switch (b) {
            case 0:
                kj4Var.q0();
                break;
            default:
                kj4Var.p0();
                break;
        }
    }
}

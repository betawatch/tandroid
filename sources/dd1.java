// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ed1 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ dd1(ed1 ed1Var, boolean z, byte b) {
        this.a = b;
        this.b = ed1Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        ed1 ed1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    ed1Var.V0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    ed1Var.Z0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}

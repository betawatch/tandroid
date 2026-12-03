// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0b b;
    public final /* synthetic */ pz4 c;

    public /* synthetic */ nxa(p0b p0bVar, pz4 pz4Var, byte b) {
        this.a = b;
        this.b = p0bVar;
        this.c = pz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pz4 pz4Var = this.c;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                if (pz4Var != null) {
                    pz4Var.dismiss();
                    p0bVar.M0 = true;
                }
                p0bVar.dismiss();
                break;
            default:
                if (pz4Var != null) {
                    pz4Var.dismiss();
                    p0bVar.M0 = true;
                }
                p0bVar.dismiss();
                break;
        }
    }
}

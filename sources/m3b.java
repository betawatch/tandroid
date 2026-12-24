// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o6b b;
    public final /* synthetic */ k25 c;

    public /* synthetic */ m3b(o6b o6bVar, k25 k25Var, byte b) {
        this.a = b;
        this.b = o6bVar;
        this.c = k25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k25 k25Var = this.c;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                if (k25Var != null) {
                    k25Var.dismiss();
                    o6bVar.M0 = true;
                }
                o6bVar.dismiss();
                break;
            default:
                if (k25Var != null) {
                    k25Var.dismiss();
                    o6bVar.M0 = true;
                }
                o6bVar.dismiss();
                break;
        }
    }
}

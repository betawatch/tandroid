// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kkb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pkb b;

    public /* synthetic */ kkb(pkb pkbVar, byte b) {
        this.a = b;
        this.b = pkbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pkb pkbVar = this.b;
        switch (b) {
            case 0:
                pkbVar.b();
                break;
            case 1:
                bm.g3(new kkb(pkbVar, (byte) 0));
                break;
            case 2:
                pkbVar.dismiss();
                break;
            default:
                gr9 gr9Var = pkbVar.I;
                if (gr9Var != null) {
                    gr9Var.a(null);
                    pkbVar.I = null;
                }
                pkbVar.dismiss();
                break;
        }
    }
}

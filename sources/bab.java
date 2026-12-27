// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdb b;
    public final /* synthetic */ f75 c;

    public /* synthetic */ bab(hdb hdbVar, f75 f75Var, byte b) {
        this.a = b;
        this.b = hdbVar;
        this.c = f75Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f75 f75Var = this.c;
        hdb hdbVar = this.b;
        switch (b) {
            case 0:
                if (f75Var != null) {
                    f75Var.dismiss();
                    hdbVar.P0 = true;
                }
                hdbVar.dismiss();
                break;
            default:
                if (f75Var != null) {
                    f75Var.dismiss();
                    hdbVar.P0 = true;
                }
                hdbVar.dismiss();
                break;
        }
    }
}

// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t4b b;
    public final /* synthetic */ b25 c;

    public /* synthetic */ p1b(t4b t4bVar, b25 b25Var, byte b) {
        this.a = b;
        this.b = t4bVar;
        this.c = b25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b25 b25Var = this.c;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                if (b25Var != null) {
                    b25Var.dismiss();
                    t4bVar.M0 = true;
                }
                t4bVar.dismiss();
                break;
            default:
                if (b25Var != null) {
                    b25Var.dismiss();
                    t4bVar.M0 = true;
                }
                t4bVar.dismiss();
                break;
        }
    }
}

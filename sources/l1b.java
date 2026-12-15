// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4b b;
    public final /* synthetic */ y15 c;

    public /* synthetic */ l1b(p4b p4bVar, y15 y15Var, byte b) {
        this.a = b;
        this.b = p4bVar;
        this.c = y15Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y15 y15Var = this.c;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                if (y15Var != null) {
                    y15Var.dismiss();
                    p4bVar.M0 = true;
                }
                p4bVar.dismiss();
                break;
            default:
                if (y15Var != null) {
                    y15Var.dismiss();
                    p4bVar.M0 = true;
                }
                p4bVar.dismiss();
                break;
        }
    }
}

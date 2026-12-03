// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;
    public final /* synthetic */ rz4 c;

    public /* synthetic */ oxa(q0b q0bVar, rz4 rz4Var, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = rz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rz4 rz4Var = this.c;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                if (rz4Var != null) {
                    rz4Var.dismiss();
                    q0bVar.M0 = true;
                }
                q0bVar.dismiss();
                break;
            default:
                if (rz4Var != null) {
                    rz4Var.dismiss();
                    q0bVar.M0 = true;
                }
                q0bVar.dismiss();
                break;
        }
    }
}

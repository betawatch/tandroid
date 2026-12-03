// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qc5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rc5 b;

    public /* synthetic */ qc5(rc5 rc5Var, byte b) {
        this.a = b;
        this.b = rc5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rc5 rc5Var = this.b;
        switch (b) {
            case 0:
                tb tbVar = rc5Var.b;
                if (tbVar != null) {
                    tbVar.setVisibility(0);
                }
                pl.f3(new qc5(rc5Var, (byte) 2), 16L);
                break;
            case 1:
                tb tbVar2 = rc5Var.b;
                if (tbVar2 != null) {
                    tbVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                rc5Var.b();
                break;
        }
    }
}

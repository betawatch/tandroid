// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oc5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pc5 b;

    public /* synthetic */ oc5(pc5 pc5Var, byte b) {
        this.a = b;
        this.b = pc5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pc5 pc5Var = this.b;
        switch (b) {
            case 0:
                tb tbVar = pc5Var.b;
                if (tbVar != null) {
                    tbVar.setVisibility(0);
                }
                ol.e3(new oc5(pc5Var, (byte) 2), 16L);
                break;
            case 1:
                tb tbVar2 = pc5Var.b;
                if (tbVar2 != null) {
                    tbVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                pc5Var.b();
                break;
        }
    }
}

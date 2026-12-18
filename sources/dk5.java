// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dk5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ek5 b;

    public /* synthetic */ dk5(ek5 ek5Var, byte b) {
        this.a = b;
        this.b = ek5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ek5 ek5Var = this.b;
        switch (b) {
            case 0:
                wb wbVar = ek5Var.b;
                if (wbVar != null) {
                    wbVar.setVisibility(0);
                }
                cm.g3(new dk5(ek5Var, (byte) 2), 16L);
                break;
            case 1:
                wb wbVar2 = ek5Var.b;
                if (wbVar2 != null) {
                    wbVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                ek5Var.b();
                break;
        }
    }
}

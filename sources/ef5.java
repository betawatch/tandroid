// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ef5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ff5 b;

    public /* synthetic */ ef5(ff5 ff5Var, byte b) {
        this.a = b;
        this.b = ff5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ff5 ff5Var = this.b;
        switch (b) {
            case 0:
                wb wbVar = ff5Var.b;
                if (wbVar != null) {
                    wbVar.setVisibility(0);
                }
                bm.g3(new ef5(ff5Var, (byte) 2), 16L);
                break;
            case 1:
                wb wbVar2 = ff5Var.b;
                if (wbVar2 != null) {
                    wbVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                ff5Var.b();
                break;
        }
    }
}

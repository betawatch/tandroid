// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gf5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf5 b;

    public /* synthetic */ gf5(hf5 hf5Var, byte b) {
        this.a = b;
        this.b = hf5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hf5 hf5Var = this.b;
        switch (b) {
            case 0:
                wb wbVar = hf5Var.b;
                if (wbVar != null) {
                    wbVar.setVisibility(0);
                }
                bm.g3(new gf5(hf5Var, (byte) 2), 16L);
                break;
            case 1:
                wb wbVar2 = hf5Var.b;
                if (wbVar2 != null) {
                    wbVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                hf5Var.b();
                break;
        }
    }
}

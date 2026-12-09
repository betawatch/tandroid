// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw0 b;
    public final /* synthetic */ String c;

    public /* synthetic */ sv0(zw0 zw0Var, String str, byte b) {
        this.a = b;
        this.b = zw0Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        zw0 zw0Var = this.b;
        switch (b) {
            case 0:
                vw0 vw0Var = zw0Var.a;
                if (vw0Var != null) {
                    vw0Var.c(str);
                    break;
                }
                break;
            default:
                zw0Var.O = false;
                zw0Var.Q = 0L;
                zw0Var.U = false;
                zw0Var.b = str;
                zw0Var.a();
                vw0 vw0Var2 = zw0Var.a;
                if (vw0Var2 != null) {
                    vw0Var2.onResume();
                    zw0Var.a.loadUrl(str);
                    break;
                }
                break;
        }
    }
}

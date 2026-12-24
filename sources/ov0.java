// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ov0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vw0 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ov0(vw0 vw0Var, String str, byte b) {
        this.a = b;
        this.b = vw0Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        vw0 vw0Var = this.b;
        switch (b) {
            case 0:
                qw0 qw0Var = vw0Var.a;
                if (qw0Var != null) {
                    qw0Var.c(str);
                    break;
                }
                break;
            default:
                vw0Var.O = false;
                vw0Var.Q = 0L;
                vw0Var.U = false;
                vw0Var.b = str;
                vw0Var.a();
                qw0 qw0Var2 = vw0Var.a;
                if (qw0Var2 != null) {
                    qw0Var2.onResume();
                    vw0Var.a.loadUrl(str);
                    break;
                }
                break;
        }
    }
}

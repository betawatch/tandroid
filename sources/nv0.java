// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class nv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uw0 b;
    public final /* synthetic */ String c;

    public /* synthetic */ nv0(uw0 uw0Var, String str, byte b) {
        this.a = b;
        this.b = uw0Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        uw0 uw0Var = this.b;
        switch (b) {
            case 0:
                qw0 qw0Var = uw0Var.a;
                if (qw0Var != null) {
                    qw0Var.c(str);
                    break;
                }
                break;
            default:
                uw0Var.O = false;
                uw0Var.Q = 0L;
                uw0Var.U = false;
                uw0Var.b = str;
                uw0Var.a();
                qw0 qw0Var2 = uw0Var.a;
                if (qw0Var2 != null) {
                    qw0Var2.onResume();
                    uw0Var.a.loadUrl(str);
                    break;
                }
                break;
        }
    }
}

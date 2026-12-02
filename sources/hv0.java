// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ow0 b;
    public final /* synthetic */ String c;

    public /* synthetic */ hv0(ow0 ow0Var, String str, byte b) {
        this.a = b;
        this.b = ow0Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ow0 ow0Var = this.b;
        switch (b) {
            case 0:
                kw0 kw0Var = ow0Var.a;
                if (kw0Var != null) {
                    kw0Var.c(str);
                    break;
                }
                break;
            default:
                ow0Var.O = false;
                ow0Var.Q = 0L;
                ow0Var.U = false;
                ow0Var.b = str;
                ow0Var.a();
                kw0 kw0Var2 = ow0Var.a;
                if (kw0Var2 != null) {
                    kw0Var2.onResume();
                    ow0Var.a.loadUrl(str);
                    break;
                }
                break;
        }
    }
}

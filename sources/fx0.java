// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ my0 b;
    public final /* synthetic */ String c;

    public /* synthetic */ fx0(my0 my0Var, String str, byte b) {
        this.a = b;
        this.b = my0Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        my0 my0Var = this.b;
        switch (b) {
            case 0:
                hy0 hy0Var = my0Var.a;
                if (hy0Var != null) {
                    hy0Var.c(str);
                    break;
                }
                break;
            default:
                my0Var.R = false;
                my0Var.T = 0L;
                my0Var.a0 = false;
                my0Var.b = str;
                my0Var.a();
                hy0 hy0Var2 = my0Var.a;
                if (hy0Var2 != null) {
                    hy0Var2.onResume();
                    my0Var.a.loadUrl(str);
                    break;
                }
                break;
        }
    }
}

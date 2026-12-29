// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class aw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx0 b;
    public final /* synthetic */ String c;

    public /* synthetic */ aw0(hx0 hx0Var, String str, byte b) {
        this.a = b;
        this.b = hx0Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        hx0 hx0Var = this.b;
        switch (b) {
            case 0:
                dx0 dx0Var = hx0Var.a;
                if (dx0Var != null) {
                    dx0Var.c(str);
                    break;
                }
                break;
            default:
                hx0Var.R = false;
                hx0Var.T = 0L;
                hx0Var.a0 = false;
                hx0Var.b = str;
                hx0Var.a();
                dx0 dx0Var2 = hx0Var.a;
                if (dx0Var2 != null) {
                    dx0Var2.onResume();
                    hx0Var.a.loadUrl(str);
                    break;
                }
                break;
        }
    }
}

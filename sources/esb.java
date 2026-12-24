// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class esb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ksb b;

    public /* synthetic */ esb(ksb ksbVar, byte b) {
        this.a = b;
        this.b = ksbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ksb ksbVar = this.b;
        switch (b) {
            case 0:
                ksbVar.b();
                break;
            case 1:
                cn.g3(new esb(ksbVar, (byte) 0));
                break;
            case 2:
                ksbVar.dismiss();
                break;
            default:
                fz9 fz9Var = ksbVar.L;
                if (fz9Var != null) {
                    fz9Var.a(null);
                    ksbVar.L = null;
                }
                ksbVar.dismiss();
                break;
        }
    }
}

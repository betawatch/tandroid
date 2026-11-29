// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ibb b;

    public /* synthetic */ cbb(ibb ibbVar, byte b) {
        this.a = b;
        this.b = ibbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ibb ibbVar = this.b;
        switch (b) {
            case 0:
                ibbVar.b();
                break;
            case 1:
                hm.c3(new cbb(ibbVar, (byte) 0));
                break;
            case 2:
                ibbVar.dismiss();
                break;
            default:
                kk9 kk9Var = ibbVar.I;
                if (kk9Var != null) {
                    kk9Var.a(null);
                    ibbVar.I = null;
                }
                ibbVar.dismiss();
                break;
        }
    }
}

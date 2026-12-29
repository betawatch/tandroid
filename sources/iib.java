// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class iib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oib b;

    public /* synthetic */ iib(oib oibVar, byte b) {
        this.a = b;
        this.b = oibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oib oibVar = this.b;
        switch (b) {
            case 0:
                oibVar.b();
                break;
            case 1:
                nm.h3(new iib(oibVar, (byte) 0));
                break;
            case 2:
                oibVar.dismiss();
                break;
            default:
                fq9 fq9Var = oibVar.L;
                if (fq9Var != null) {
                    fq9Var.a(null);
                    oibVar.L = null;
                }
                oibVar.dismiss();
                break;
        }
    }
}

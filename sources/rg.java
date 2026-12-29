// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tm7 b;

    public /* synthetic */ rg(tm7 tm7Var, byte b) {
        this.a = b;
        this.b = tm7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tm7 tm7Var = this.b;
        switch (b) {
            case 0:
                tm7Var.n(false);
                break;
            case 1:
                tm7Var.n(false);
                break;
            default:
                tm7Var.n(true);
                break;
        }
    }
}

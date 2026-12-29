// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ad6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd6 b;

    public /* synthetic */ ad6(dd6 dd6Var, byte b) {
        this.a = b;
        this.b = dd6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dd6 dd6Var = this.b;
        switch (b) {
            case 0:
                dd6Var.b();
                break;
            case 1:
                dd6Var.v(new wrf(), false);
                break;
            default:
                dd6Var.c();
                break;
        }
    }
}

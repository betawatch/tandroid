// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class u00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e10 b;

    public /* synthetic */ u00(e10 e10Var, byte b) {
        this.a = b;
        this.b = e10Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e10 e10Var = this.b;
        switch (b) {
            case 0:
                e10Var.onBackPressed();
                break;
            default:
                e10Var.W0();
                break;
        }
    }
}

// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class av3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv3 b;
    public final /* synthetic */ dv3 c;

    public /* synthetic */ av3(cv3 cv3Var, dv3 dv3Var, byte b) {
        this.a = b;
        this.b = cv3Var;
        this.c = dv3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dv3 dv3Var = this.c;
        cv3 cv3Var = this.b;
        switch (b) {
            case 0:
                dv3Var.J(cv3Var.a, cv3Var.b);
                break;
            default:
                dv3Var.z(cv3Var.a, cv3Var.b);
                break;
        }
    }
}

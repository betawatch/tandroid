// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class lia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g10 b;

    public /* synthetic */ lia(g10 g10Var, byte b) {
        this.a = b;
        this.b = g10Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g10 g10Var = this.b;
        switch (b) {
            case 0:
                cn.I3(((oha) g10Var.j2).h);
                break;
            default:
                g10Var.requestFocus();
                break;
        }
    }
}

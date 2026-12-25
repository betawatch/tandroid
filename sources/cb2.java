// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class cb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t04 b;

    public /* synthetic */ cb2(t04 t04Var, byte b) {
        this.a = b;
        this.b = t04Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t04 t04Var = this.b;
        switch (b) {
            case 0:
                s04 s04Var = t04Var.d;
                s04Var.requestFocus();
                cn.I3(s04Var);
                break;
            default:
                cn.x1(t04Var.d);
                break;
        }
    }
}

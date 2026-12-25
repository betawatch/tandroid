// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class frb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mrb b;

    public /* synthetic */ frb(mrb mrbVar, byte b) {
        this.a = b;
        this.b = mrbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mrb mrbVar = this.b;
        switch (b) {
            case 0:
                mrbVar.b();
                break;
            case 1:
                cn.g3(new frb(mrbVar, (byte) 0));
                break;
            case 2:
                mrbVar.dismiss();
                break;
            default:
                yw9 yw9Var = mrbVar.L;
                if (yw9Var != null) {
                    yw9Var.a(null);
                    mrbVar.L = null;
                }
                mrbVar.dismiss();
                break;
        }
    }
}

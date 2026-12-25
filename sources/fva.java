// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jwa b;

    public /* synthetic */ fva(jwa jwaVar, byte b) {
        this.a = b;
        this.b = jwaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jwa jwaVar = this.b;
        switch (b) {
            case 0:
                jwaVar.u2 = true;
                mz4 mz4Var = jwaVar.s2;
                mz4Var.r.setText("");
                cn.I3(mz4Var.r);
                break;
            default:
                sy6 sy6Var = new sy6((byte) 23);
                if (!jwaVar.d) {
                    sy6Var.run();
                    break;
                } else {
                    mz4 mz4Var2 = jwaVar.s2;
                    if (mz4Var2 != null) {
                        cn.x1(mz4Var2.r);
                    }
                    cn.h3(sy6Var, 300L);
                    break;
                }
        }
    }
}

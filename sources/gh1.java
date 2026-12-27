// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih1 b;

    public /* synthetic */ gh1(ih1 ih1Var, byte b) {
        this.a = b;
        this.b = ih1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ih1 ih1Var = this.b;
        switch (b) {
            case 0:
                hh1 hh1Var = ih1Var.a;
                if (hh1Var != null) {
                    hh1Var.d.requestFocus();
                    an.J3(ih1Var.a.d);
                    break;
                }
                break;
            default:
                ih1Var.h0();
                break;
        }
    }
}

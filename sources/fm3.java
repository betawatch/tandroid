// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mm3 b;

    public /* synthetic */ fm3(mm3 mm3Var, byte b) {
        this.a = b;
        this.b = mm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mm3 mm3Var = this.b;
        switch (b) {
            case 0:
                for (am3 am3Var : mm3Var.S.f0) {
                    ((ra6) am3Var.a.getLayoutManager()).u = false;
                }
                break;
            default:
                mm3Var.K();
                break;
        }
    }
}

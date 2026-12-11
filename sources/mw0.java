// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw0 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw3 b;

    public /* synthetic */ mw0(hw3 hw3Var, byte b) {
        this.a = b;
        this.b = hw3Var;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        hw3 hw3Var = this.b;
        switch (b) {
            case 0:
                am.w1(hw3Var);
                am.g3((Runnable) obj, 80L);
                break;
            default:
                hw3Var.I(((Integer) obj).intValue());
                break;
        }
    }
}

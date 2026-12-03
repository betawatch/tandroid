// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lt1 b;

    public /* synthetic */ kt1(lt1 lt1Var, byte b) {
        this.a = b;
        this.b = lt1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lt1 lt1Var = this.b;
        switch (b) {
            case 0:
                ns1 ns1Var = lt1Var.I.a0;
                if (ns1Var != null) {
                    ns1Var.o1();
                    break;
                }
                break;
            default:
                ns1 ns1Var2 = lt1Var.I.a0;
                if (ns1Var2 != null) {
                    ns1Var2.U0 = false;
                    oz1 oz1Var = ns1Var2.V0;
                    if (oz1Var != null) {
                        oz1Var.s(false);
                        break;
                    }
                }
                break;
        }
    }
}

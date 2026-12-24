// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su7 b;
    public final /* synthetic */ tu7 c;

    public /* synthetic */ bu7(su7 su7Var, tu7 tu7Var, byte b) {
        this.a = b;
        this.b = su7Var;
        this.c = tu7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tu7 tu7Var = this.c;
        su7 su7Var = this.b;
        switch (b) {
            case 0:
                su7Var.y0(tu7Var.g);
                break;
            case 1:
                su7Var.y0(tu7Var.h);
                break;
            case 2:
                su7Var.y0(tu7Var.d);
                break;
            default:
                su7Var.getClass();
                if (!tu7Var.j) {
                    tu7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        nu7 nu7Var = su7Var.b[i].h;
                        if (nu7Var != null) {
                            nu7Var.g3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}

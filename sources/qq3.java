// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ar3 b;

    public /* synthetic */ qq3(ar3 ar3Var, byte b) {
        this.a = b;
        this.b = ar3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ar3 ar3Var = this.b;
        switch (b) {
            case 0:
                fo4 fo4Var = ar3Var.E0;
                if (fo4Var != null) {
                    ((hm3) fo4Var).i(false, null, ar3Var.C0, ar3Var.D0);
                    break;
                }
                break;
            default:
                ar3Var.c = xq3.d;
                ar3Var.M.clear();
                int i = ar3Var.J0;
                if (i >= 0 && i < ar3Var.b()) {
                    ar3Var.g(ar3Var.J0);
                }
                ar3Var.P();
                break;
        }
    }
}

// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mn6 b;

    public /* synthetic */ cn6(mn6 mn6Var, byte b) {
        this.a = b;
        this.b = mn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mn6 mn6Var = this.b;
        switch (b) {
            case 0:
                kn6 kn6Var = mn6Var.a;
                nn6 nn6Var = mn6Var.h0;
                kn6 kn6Var2 = mn6Var.b;
                if (kn6Var2 != null) {
                    if (nn6Var.d0) {
                        kn6Var.clearFocus();
                        kn6Var2.clearFocus();
                    } else if (kn6Var.length() != 0) {
                        kn6Var2.requestFocus();
                        if (!mn6Var.U) {
                            kn6Var2.setSelection(kn6Var2.length());
                        }
                        nn6Var.N1(kn6Var2);
                    } else {
                        kn6Var.requestFocus();
                        nn6Var.N1(kn6Var);
                    }
                }
                if (nn6Var.G == 0) {
                    mn6Var.s();
                    break;
                }
                break;
            case 1:
                mn6Var.postDelayed(new cn6(mn6Var, (byte) 2), 200L);
                break;
            case 2:
                mn6Var.h(null);
                break;
            case 3:
                mn6Var.t(true);
                break;
            default:
                mn6Var.h0.N1(mn6Var.b);
                break;
        }
    }
}

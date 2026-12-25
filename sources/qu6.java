// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ av6 b;

    public /* synthetic */ qu6(av6 av6Var, byte b) {
        this.a = b;
        this.b = av6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        av6 av6Var = this.b;
        switch (b) {
            case 0:
                yu6 yu6Var = av6Var.a;
                bv6 bv6Var = av6Var.m0;
                yu6 yu6Var2 = av6Var.b;
                if (yu6Var2 != null) {
                    if (bv6Var.g0) {
                        yu6Var.clearFocus();
                        yu6Var2.clearFocus();
                    } else if (yu6Var.length() != 0) {
                        yu6Var2.requestFocus();
                        if (!av6Var.c0) {
                            yu6Var2.setSelection(yu6Var2.length());
                        }
                        bv6Var.d2(yu6Var2);
                    } else {
                        yu6Var.requestFocus();
                        bv6Var.d2(yu6Var);
                    }
                }
                if (bv6Var.J == 0) {
                    av6Var.s();
                    break;
                }
                break;
            case 1:
                av6Var.postDelayed(new qu6(av6Var, (byte) 2), 200L);
                break;
            case 2:
                av6Var.h(null);
                break;
            case 3:
                av6Var.m0.d2(av6Var.b);
                break;
            case 4:
                av6Var.R = true;
                av6Var.h(null);
                break;
            default:
                av6Var.t(true);
                break;
        }
    }
}

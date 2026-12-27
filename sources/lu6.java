// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uu6 b;

    public /* synthetic */ lu6(uu6 uu6Var, byte b) {
        this.a = b;
        this.b = uu6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uu6 uu6Var = this.b;
        switch (b) {
            case 0:
                su6 su6Var = uu6Var.a;
                vu6 vu6Var = uu6Var.m0;
                su6 su6Var2 = uu6Var.b;
                if (su6Var2 != null) {
                    if (vu6Var.g0) {
                        su6Var.clearFocus();
                        su6Var2.clearFocus();
                    } else if (su6Var.length() != 0) {
                        su6Var2.requestFocus();
                        if (!uu6Var.c0) {
                            su6Var2.setSelection(su6Var2.length());
                        }
                        vu6Var.d2(su6Var2);
                    } else {
                        su6Var.requestFocus();
                        vu6Var.d2(su6Var);
                    }
                }
                if (vu6Var.J == 0) {
                    uu6Var.s();
                    break;
                }
                break;
            case 1:
                uu6Var.postDelayed(new lu6(uu6Var, (byte) 2), 200L);
                break;
            case 2:
                uu6Var.h(null);
                break;
            case 3:
                uu6Var.m0.d2(uu6Var.b);
                break;
            case 4:
                uu6Var.R = true;
                uu6Var.h(null);
                break;
            default:
                uu6Var.t(true);
                break;
        }
    }
}

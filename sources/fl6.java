// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fl6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ql6 b;

    public /* synthetic */ fl6(ql6 ql6Var, byte b) {
        this.a = b;
        this.b = ql6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ql6 ql6Var = this.b;
        switch (b) {
            case 0:
                nl6 nl6Var = ql6Var.a;
                rl6 rl6Var = ql6Var.h0;
                nl6 nl6Var2 = ql6Var.b;
                if (nl6Var2 != null) {
                    if (rl6Var.d0) {
                        nl6Var.clearFocus();
                        nl6Var2.clearFocus();
                    } else if (nl6Var.length() != 0) {
                        nl6Var2.requestFocus();
                        if (!ql6Var.U) {
                            nl6Var2.setSelection(nl6Var2.length());
                        }
                        rl6Var.M1(nl6Var2);
                    } else {
                        nl6Var.requestFocus();
                        rl6Var.M1(nl6Var);
                    }
                }
                if (rl6Var.G == 0) {
                    ql6Var.s();
                    break;
                }
                break;
            case 1:
                ql6Var.postDelayed(new fl6(ql6Var, (byte) 2), 200L);
                break;
            case 2:
                ql6Var.h(null);
                break;
            case 3:
                ql6Var.t(true);
                break;
            default:
                ql6Var.h0.M1(ql6Var.b);
                break;
        }
    }
}

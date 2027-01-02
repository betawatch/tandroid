// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj6 b;

    public /* synthetic */ fj6(oj6 oj6Var, byte b) {
        this.a = b;
        this.b = oj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oj6 oj6Var = this.b;
        switch (b) {
            case 0:
                mj6 mj6Var = oj6Var.a;
                pj6 pj6Var = oj6Var.n0;
                mj6 mj6Var2 = oj6Var.b;
                if (mj6Var2 != null) {
                    if (pj6Var.g0) {
                        mj6Var.clearFocus();
                        mj6Var2.clearFocus();
                    } else if (mj6Var.length() != 0) {
                        mj6Var2.requestFocus();
                        if (!oj6Var.d0) {
                            mj6Var2.setSelection(mj6Var2.length());
                        }
                        pj6Var.d2(mj6Var2);
                    } else {
                        mj6Var.requestFocus();
                        pj6Var.d2(mj6Var);
                    }
                }
                if (pj6Var.J == 0) {
                    oj6Var.s();
                    break;
                }
                break;
            case 1:
                oj6Var.postDelayed(new fj6(oj6Var, (byte) 2), 200L);
                break;
            case 2:
                oj6Var.h(null);
                break;
            case 3:
                oj6Var.R = true;
                oj6Var.h(null);
                break;
            case 4:
                oj6Var.n0.d2(oj6Var.b);
                break;
            default:
                oj6Var.t(true);
                break;
        }
    }
}

// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jo6 b;

    public /* synthetic */ ao6(jo6 jo6Var, byte b) {
        this.a = b;
        this.b = jo6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jo6 jo6Var = this.b;
        switch (b) {
            case 0:
                ho6 ho6Var = jo6Var.a;
                ko6 ko6Var = jo6Var.h0;
                ho6 ho6Var2 = jo6Var.b;
                if (ho6Var2 != null) {
                    if (ko6Var.d0) {
                        ho6Var.clearFocus();
                        ho6Var2.clearFocus();
                    } else if (ho6Var.length() != 0) {
                        ho6Var2.requestFocus();
                        if (!jo6Var.U) {
                            ho6Var2.setSelection(ho6Var2.length());
                        }
                        ko6Var.O1(ho6Var2);
                    } else {
                        ho6Var.requestFocus();
                        ko6Var.O1(ho6Var);
                    }
                }
                if (ko6Var.G == 0) {
                    jo6Var.s();
                    break;
                }
                break;
            case 1:
                jo6Var.postDelayed(new ao6(jo6Var, (byte) 2), 200L);
                break;
            case 2:
                jo6Var.h(null);
                break;
            case 3:
                jo6Var.t(true);
                break;
            default:
                jo6Var.h0.O1(jo6Var.b);
                break;
        }
    }
}

// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ku4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu4 b;

    public /* synthetic */ ku4(qu4 qu4Var, byte b) {
        this.a = b;
        this.b = qu4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qu4 qu4Var = this.b;
        switch (b) {
            case 0:
                qu4Var.t();
                if (qu4Var.b.g()) {
                    cn.h3(this, 500L);
                    break;
                }
                break;
            default:
                if (!qu4Var.b.B()) {
                    qu4Var.y = false;
                    qu4Var.q(false);
                    qu4Var.A = false;
                    break;
                } else {
                    cn.h3(this, 1500L);
                    break;
                }
        }
    }
}

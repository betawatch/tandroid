// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class kl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ll9 b;

    public /* synthetic */ kl9(ll9 ll9Var, byte b) {
        this.a = b;
        this.b = ll9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ll9 ll9Var = this.b;
        switch (b) {
            case 0:
                int i = ll9Var.a;
                ml9 ml9Var = ll9Var.w;
                if (i != 0) {
                    ml9Var.onBackPressed();
                    break;
                } else {
                    ml9Var.dismiss();
                    break;
                }
            default:
                nm.J3(ll9Var.n.d);
                break;
        }
    }
}

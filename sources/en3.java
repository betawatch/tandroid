// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class en3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ln3 b;

    public /* synthetic */ en3(ln3 ln3Var, byte b) {
        this.a = b;
        this.b = ln3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ln3 ln3Var = this.b;
        switch (b) {
            case 0:
                for (zm3 zm3Var : ln3Var.V.i0) {
                    ((xb6) zm3Var.a.getLayoutManager()).u = false;
                }
                break;
            default:
                ln3Var.K();
                break;
        }
    }
}

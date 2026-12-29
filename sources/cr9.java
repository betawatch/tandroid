// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class cr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs9 b;
    public final /* synthetic */ lh9 c;

    public /* synthetic */ cr9(fs9 fs9Var, lh9 lh9Var, byte b) {
        this.a = b;
        this.b = fs9Var;
        this.c = lh9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lh9 lh9Var = this.c;
        fs9 fs9Var = this.b;
        switch (b) {
            case 0:
                fs9Var.setItemAnimator(lh9Var);
                break;
            case 1:
                fs9Var.setItemAnimator(lh9Var);
                break;
            default:
                fs9Var.setItemAnimator(lh9Var);
                break;
        }
    }
}

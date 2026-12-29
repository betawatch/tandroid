// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class p41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v31 b;

    public /* synthetic */ p41(v31 v31Var, byte b) {
        this.a = b;
        this.b = v31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v31 v31Var = this.b;
        switch (b) {
            case 0:
                v31Var.performHapticFeedback(3, 2);
                break;
            default:
                v31Var.performHapticFeedback(3, 2);
                break;
        }
    }
}

// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ co8 b;

    public /* synthetic */ ao8(co8 co8Var, byte b) {
        this.a = b;
        this.b = co8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        co8 co8Var = this.b;
        switch (b) {
            case 0:
                co8Var.d.a(false);
                break;
            default:
                Runnable runnable = co8Var.L;
                co8Var.L = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = co8Var.M;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}

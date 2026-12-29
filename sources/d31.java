// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class d31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t31 b;

    public /* synthetic */ d31(t31 t31Var, byte b) {
        this.a = b;
        this.b = t31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t31 t31Var = this.b;
        switch (b) {
            case 0:
                t31Var.onExitTransitionStart();
                break;
            case 1:
                t31Var.onEnterTransitionStart();
                break;
            default:
                try {
                    t31Var.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}

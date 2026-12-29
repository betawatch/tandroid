// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class my9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ py9 b;

    public /* synthetic */ my9(py9 py9Var, byte b) {
        this.a = b;
        this.b = py9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        py9 py9Var = this.b;
        switch (b) {
            case 0:
                py9Var.c();
                break;
            default:
                py9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(i63.h).setDuration(280L).start();
                py9Var.c = System.currentTimeMillis();
                py9Var.invalidate();
                try {
                    py9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                nm.i3(py9Var.h, 59500L);
                break;
        }
    }
}

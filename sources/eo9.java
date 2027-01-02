// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class eo9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ho9 b;

    public /* synthetic */ eo9(ho9 ho9Var, byte b) {
        this.a = b;
        this.b = ho9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ho9 ho9Var = this.b;
        switch (b) {
            case 0:
                ho9Var.c();
                break;
            default:
                ho9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(q33.h).setDuration(280L).start();
                ho9Var.c = System.currentTimeMillis();
                ho9Var.invalidate();
                try {
                    ho9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                pm.i3(ho9Var.h, 59500L);
                break;
        }
    }
}

// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class nv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv9 b;

    public /* synthetic */ nv9(qv9 qv9Var, byte b) {
        this.a = b;
        this.b = qv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qv9 qv9Var = this.b;
        switch (b) {
            case 0:
                qv9Var.c();
                break;
            default:
                qv9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(n63.h).setDuration(280L).start();
                qv9Var.c = System.currentTimeMillis();
                qv9Var.invalidate();
                try {
                    qv9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                ul.f3(qv9Var.h, 59500L);
                break;
        }
    }
}

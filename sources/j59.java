// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j59 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m59 b;

    public /* synthetic */ j59(m59 m59Var, byte b) {
        this.a = b;
        this.b = m59Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                if (this.b.a.getImageReceiver().x() != null && !this.b.a.getImageReceiver().x().m0 && !this.b.a.getImageReceiver().x().u()) {
                    this.b.a.getImageReceiver().x().start();
                }
                this.b.I = false;
                break;
            default:
                m59 m59Var = this.b;
                o59 o59Var = m59Var.T;
                try {
                    m59Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                o59Var.q0 = o59Var.a0.indexOf(m59Var.e);
                o59Var.p0 = m59Var.e;
                o59Var.invalidate();
                break;
        }
    }
}

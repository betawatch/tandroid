// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class db9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gb9 b;

    public /* synthetic */ db9(gb9 gb9Var, byte b) {
        this.a = b;
        this.b = gb9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                if (this.b.a.getImageReceiver().y() != null && !this.b.a.getImageReceiver().y().l0 && !this.b.a.getImageReceiver().y().u()) {
                    this.b.a.getImageReceiver().y().start();
                }
                this.b.F = false;
                break;
            default:
                gb9 gb9Var = this.b;
                ib9 ib9Var = gb9Var.Q;
                try {
                    gb9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                ib9Var.n0 = ib9Var.U.indexOf(gb9Var.e);
                ib9Var.m0 = gb9Var.e;
                ib9Var.invalidate();
                break;
        }
    }
}

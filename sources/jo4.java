// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class jo4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qo4 b;

    public /* synthetic */ jo4(qo4 qo4Var, byte b) {
        this.a = b;
        this.b = qo4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qo4 qo4Var = this.b;
        switch (b) {
            case 0:
                qo4Var.t();
                if (qo4Var.b.g()) {
                    ol.e3(this, 500L);
                    break;
                }
                break;
            default:
                if (!qo4Var.b.D()) {
                    qo4Var.x = false;
                    qo4Var.q(false);
                    qo4Var.z = false;
                    break;
                } else {
                    ol.e3(this, 1500L);
                    break;
                }
        }
    }
}

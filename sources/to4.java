// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class to4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap4 b;

    public /* synthetic */ to4(ap4 ap4Var, byte b) {
        this.a = b;
        this.b = ap4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ap4 ap4Var = this.b;
        switch (b) {
            case 0:
                ap4Var.t();
                if (ap4Var.b.g()) {
                    ul.f3(this, 500L);
                    break;
                }
                break;
            default:
                if (!ap4Var.b.K()) {
                    ap4Var.x = false;
                    ap4Var.q(false);
                    ap4Var.z = false;
                    break;
                } else {
                    ul.f3(this, 1500L);
                    break;
                }
        }
    }
}

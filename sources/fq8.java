// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fq8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iq8 b;

    public /* synthetic */ fq8(iq8 iq8Var, byte b) {
        this.a = b;
        this.b = iq8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iq8 iq8Var = this.b;
        switch (b) {
            case 0:
                iq8Var.a(true);
                break;
            default:
                iq8Var.d();
                break;
        }
    }
}

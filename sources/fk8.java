// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fk8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jk8 b;

    public /* synthetic */ fk8(jk8 jk8Var, byte b) {
        this.a = b;
        this.b = jk8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jk8 jk8Var = this.b;
        switch (b) {
            case 0:
                jk8Var.d();
                break;
            default:
                jk8Var.f();
                break;
        }
    }
}

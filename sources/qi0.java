// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class qi0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ si0 b;

    public /* synthetic */ qi0(si0 si0Var, byte b) {
        this.a = b;
        this.b = si0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        si0 si0Var = this.b;
        switch (b) {
            case 0:
                si0Var.a(null, false);
                break;
            default:
                si0Var.b(true);
                break;
        }
    }
}

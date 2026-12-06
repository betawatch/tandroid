// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class sf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dx5 b;
    public final /* synthetic */ bg6 c;

    public /* synthetic */ sf6(dx5 dx5Var, bg6 bg6Var, byte b) {
        this.a = b;
        this.b = dx5Var;
        this.c = bg6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bg6 bg6Var = this.c;
        dx5 dx5Var = this.b;
        switch (b) {
            case 0:
                dx5Var.run();
                bg6Var.a();
                break;
            default:
                dx5Var.run();
                bg6Var.a();
                break;
        }
    }
}

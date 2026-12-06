// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class sa1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ua1 b;

    public /* synthetic */ sa1(ua1 ua1Var, byte b) {
        this.a = b;
        this.b = ua1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ua1 ua1Var = this.b;
        switch (b) {
            case 0:
                ua1Var.x = false;
                ua1Var.c();
                break;
            default:
                ua1Var.a.setVisibility(4);
                break;
        }
    }
}

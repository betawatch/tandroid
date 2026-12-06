// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class pn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ un4 b;
    public final /* synthetic */ ax9 c;

    public /* synthetic */ pn4(un4 un4Var, ax9 ax9Var, byte b) {
        this.a = b;
        this.b = un4Var;
        this.c = ax9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ax9 ax9Var = this.c;
        un4 un4Var = this.b;
        un4Var.getClass();
        switch (b) {
            case 0:
                ul.f3(new pn4(un4Var, ax9Var, (byte) 1), 320L);
                break;
            default:
                ax9Var.a(new cm3(un4Var, (byte) 9));
                break;
        }
    }
}

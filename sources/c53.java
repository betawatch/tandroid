// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class c53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j43 b;
    public final /* synthetic */ wy4 c;

    public /* synthetic */ c53(j43 j43Var, wy4 wy4Var, byte b) {
        this.a = b;
        this.b = j43Var;
        this.c = wy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        j43 j43Var = this.b;
        switch (b) {
            case 0:
                j43Var.F(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new vy4("No provider data returned", (byte) 2);
                }
                j43Var.F(obj);
                break;
            default:
                j43Var.F(obj);
                break;
        }
    }
}

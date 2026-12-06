// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class gf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pv2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ gf7(pv2 pv2Var, int i, byte b) {
        this.a = b;
        this.b = pv2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        pv2 pv2Var = this.b;
        switch (b) {
            case 0:
                pv2Var.accept(Integer.valueOf(i));
                break;
            default:
                pv2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}

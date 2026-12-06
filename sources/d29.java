// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class d29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g29 b;
    public final /* synthetic */ int c;

    public /* synthetic */ d29(g29 g29Var, int i, byte b) {
        this.a = b;
        this.b = g29Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        g29 g29Var = this.b;
        switch (b) {
            case 0:
                g29Var.b.e(i, g29Var.d.i(i));
                break;
            default:
                g29Var.b.e(i, g29Var.d.i(i));
                break;
        }
    }
}

// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class uf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ uf6(fg6 fg6Var, int i, byte b) {
        this.a = b;
        this.b = fg6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fg6 fg6Var = this.b;
        switch (b) {
            case 0:
                fg6Var.P = false;
                fg6Var.j(i);
                break;
            case 1:
                fg6Var.P = false;
                fg6Var.j(i);
                break;
            case 2:
                fg6Var.Z0(i, null, true, null);
                break;
            default:
                fg6Var.Z0(i, null, true, null);
                break;
        }
    }
}

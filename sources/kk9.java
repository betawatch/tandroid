// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class kk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nk9 b;

    public /* synthetic */ kk9(nk9 nk9Var, byte b) {
        this.a = b;
        this.b = nk9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nk9 nk9Var = this.b;
        switch (b) {
            case 0:
                gk9 gk9Var = nk9Var.c;
                if (!gk9Var.k.isEmpty()) {
                    gk9Var.k.clear();
                    gk9Var.p();
                    break;
                }
                break;
            case 1:
                gk9 gk9Var2 = nk9Var.c;
                if (!gk9Var2.l.isEmpty()) {
                    gk9Var2.l.clear();
                    gk9Var2.p();
                    break;
                }
                break;
            case 2:
                gk9 gk9Var3 = nk9Var.c;
                if (!gk9Var3.m.isEmpty()) {
                    gk9Var3.m.clear();
                    gk9Var3.p();
                    break;
                }
                break;
            case 3:
                nk9Var.c.t(fk9.a);
                break;
            case 4:
                nk9Var.c.t(fk9.b);
                break;
            default:
                nk9Var.c.t(fk9.c);
                break;
        }
    }
}

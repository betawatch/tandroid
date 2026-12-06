// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ph9 b;

    public /* synthetic */ jh9(ph9 ph9Var, byte b) {
        this.a = b;
        this.b = ph9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ph9 ph9Var = this.b;
        switch (b) {
            case 0:
                oh9 oh9Var = ph9Var.a;
                if (oh9Var != null) {
                    oh9Var.p();
                    break;
                }
                break;
            case 1:
                ph9Var.c.a(ph9Var.r);
                nh9 nh9Var = ph9Var.d;
                nh9Var.getClass();
                nh9Var.postRunnable(new mh9(nh9Var, (byte) 1));
                ph9Var.d = null;
                break;
            default:
                ph9Var.c.q(ph9Var.y);
                break;
        }
    }
}

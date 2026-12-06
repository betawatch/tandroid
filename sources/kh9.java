// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class kh9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lh9 b;

    public /* synthetic */ kh9(lh9 lh9Var, byte b) {
        this.a = b;
        this.b = lh9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lh9 lh9Var = this.b;
        switch (b) {
            case 0:
                nh9 nh9Var = lh9Var.b.d;
                if (nh9Var != null) {
                    nh9Var.postRunnable(nh9Var.x);
                    break;
                }
                break;
            case 1:
                nh9 nh9Var2 = lh9Var.b.d;
                if (nh9Var2 != null) {
                    nh9Var2.postRunnable(nh9Var2.x);
                    break;
                }
                break;
            default:
                ph9 ph9Var = lh9Var.b;
                nh9 nh9Var3 = ph9Var.d;
                nh9Var3.getClass();
                nh9Var3.postRunnable(new mh9(nh9Var3, (byte) 1));
                ph9Var.d = null;
                break;
        }
    }
}

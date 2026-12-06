// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class fe4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ne4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ fe4(ne4 ne4Var, int i, byte b) {
        this.a = b;
        this.b = ne4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ne4 ne4Var = this.b;
        switch (b) {
            case 0:
                bf4 bf4Var = ne4Var.g0;
                if (bf4Var != null) {
                    bf4Var.b(ne4Var, i);
                }
                ne4Var.g();
                break;
            case 1:
                ne4Var.F0.add(Integer.valueOf(i));
                break;
            case 2:
                ne4Var.F0.remove(Integer.valueOf(i));
                break;
            default:
                ne4Var.F0.remove(Integer.valueOf(i));
                break;
        }
    }
}

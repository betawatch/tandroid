// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class s18 implements g59 {
    public static final yt7 c = new yt7(8);
    public static final vs2 d = new vs2(6);
    public ag3 a;
    public volatile g59 b;

    public s18(yt7 yt7Var, g59 g59Var) {
        this.a = yt7Var;
        this.b = g59Var;
    }

    public final void a(ag3 ag3Var) {
        g59 g59Var;
        g59 g59Var2;
        g59 g59Var3 = this.b;
        vs2 vs2Var = d;
        if (g59Var3 != vs2Var) {
            ag3Var.e(g59Var3);
            return;
        }
        synchronized (this) {
            g59Var = this.b;
            if (g59Var != vs2Var) {
                g59Var2 = g59Var;
            } else {
                this.a = new ns6(this.a, ag3Var, (byte) 11);
                g59Var2 = null;
            }
        }
        if (g59Var2 != null) {
            ag3Var.e(g59Var);
        }
    }

    @Override // g59
    public final Object get() {
        return this.b.get();
    }
}

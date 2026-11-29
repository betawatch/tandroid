// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t52 b;
    public final /* synthetic */ rl5 c;

    public /* synthetic */ m52(t52 t52Var, rl5 rl5Var, byte b) {
        this.a = b;
        this.b = t52Var;
        this.c = rl5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rl5 rl5Var = this.c;
        t52 t52Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((hn2) rl5Var).w();
                } catch (Exception unused) {
                }
                hm.c3(new m52(t52Var, rl5Var, (byte) 1));
                break;
            default:
                t52Var.T(rl5Var);
                break;
        }
    }
}

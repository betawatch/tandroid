// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y08 b;
    public final /* synthetic */ z08 c;

    public /* synthetic */ h08(y08 y08Var, z08 z08Var, byte b) {
        this.a = b;
        this.b = y08Var;
        this.c = z08Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z08 z08Var = this.c;
        y08 y08Var = this.b;
        switch (b) {
            case 0:
                y08Var.F0(z08Var.g);
                break;
            case 1:
                y08Var.F0(z08Var.h);
                break;
            case 2:
                y08Var.F0(z08Var.d);
                break;
            default:
                y08Var.getClass();
                if (!z08Var.j) {
                    z08Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        t08 t08Var = y08Var.b[i].h;
                        if (t08Var != null) {
                            t08Var.j3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}

// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq7 b;
    public final /* synthetic */ iq7 c;

    public /* synthetic */ sp7(hq7 hq7Var, iq7 iq7Var, byte b) {
        this.a = b;
        this.b = hq7Var;
        this.c = iq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iq7 iq7Var = this.c;
        hq7 hq7Var = this.b;
        switch (b) {
            case 0:
                hq7Var.n0(iq7Var.g);
                break;
            case 1:
                hq7Var.n0(iq7Var.h);
                break;
            case 2:
                hq7Var.n0(iq7Var.d);
                break;
            default:
                hq7Var.getClass();
                if (!iq7Var.j) {
                    iq7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        dq7 dq7Var = hq7Var.b[i].g;
                        if (dq7Var != null) {
                            dq7Var.g3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}

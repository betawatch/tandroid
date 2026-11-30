// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hz8 b;

    public /* synthetic */ dz8(hz8 hz8Var, byte b) {
        this.a = b;
        this.b = hz8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hz8 hz8Var = this.b;
        switch (b) {
            case 0:
                if (!hz8Var.T && !hz8Var.S) {
                    hz8Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!hz8Var.T && !hz8Var.S) {
                    uk0.c(hz8Var.F, hz8Var.h);
                    hz8Var.G.d();
                    lvc lvcVar = hz8Var.r;
                    dz8 dz8Var = new dz8(hz8Var, (byte) 0);
                    fvc fvcVar = lvcVar.E;
                    if (fvcVar == null) {
                        dz8Var.run();
                        break;
                    } else if (fvcVar.b == null) {
                        fvcVar.d = dz8Var;
                        break;
                    } else {
                        dz8Var.run();
                        break;
                    }
                }
                break;
        }
    }
}

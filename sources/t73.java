// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z73 b;

    public /* synthetic */ t73(z73 z73Var, byte b) {
        this.a = b;
        this.b = z73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z73 z73Var = this.b;
        switch (b) {
            case 0:
                z73Var.a.invalidate();
                break;
            default:
                p7a p7aVar = z73Var.c;
                if (p7aVar.getParent() != null) {
                    if (z73Var.d) {
                        bm.E2(p7aVar);
                    } else {
                        try {
                            z73Var.b.removeView(p7aVar);
                        } catch (Exception unused) {
                        }
                    }
                    j49 j49Var = z73Var.q;
                    if (j49Var != null) {
                        j49Var.run();
                        break;
                    }
                }
                break;
        }
    }
}

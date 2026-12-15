// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                n7a n7aVar = z73Var.c;
                if (n7aVar.getParent() != null) {
                    if (z73Var.d) {
                        bm.E2(n7aVar);
                    } else {
                        try {
                            z73Var.b.removeView(n7aVar);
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

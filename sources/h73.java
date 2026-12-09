// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n73 b;

    public /* synthetic */ h73(n73 n73Var, byte b) {
        this.a = b;
        this.b = n73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n73 n73Var = this.b;
        switch (b) {
            case 0:
                n73Var.a.invalidate();
                break;
            default:
                pu puVar = n73Var.c;
                if (puVar.getParent() != null) {
                    if (n73Var.d) {
                        bm.E2(puVar);
                    } else {
                        try {
                            n73Var.b.removeView(puVar);
                        } catch (Exception unused) {
                        }
                    }
                    o39 o39Var = n73Var.q;
                    if (o39Var != null) {
                        o39Var.run();
                        break;
                    }
                }
                break;
        }
    }
}

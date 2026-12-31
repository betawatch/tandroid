// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class h53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n53 b;

    public /* synthetic */ h53(n53 n53Var, byte b) {
        this.a = b;
        this.b = n53Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n53 n53Var = this.b;
        switch (b) {
            case 0:
                n53Var.a.invalidate();
                break;
            default:
                o2a o2aVar = n53Var.c;
                if (o2aVar.getParent() != null) {
                    if (n53Var.d) {
                        pm.F2(o2aVar);
                    } else {
                        try {
                            n53Var.b.removeView(o2aVar);
                        } catch (Exception unused) {
                        }
                    }
                    nv8 nv8Var = n53Var.q;
                    if (nv8Var != null) {
                        nv8Var.run();
                        break;
                    }
                }
                break;
        }
    }
}

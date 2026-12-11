// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class f73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l73 b;

    public /* synthetic */ f73(l73 l73Var, byte b) {
        this.a = b;
        this.b = l73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l73 l73Var = this.b;
        switch (b) {
            case 0:
                l73Var.a.invalidate();
                break;
            default:
                f6a f6aVar = l73Var.c;
                if (f6aVar.getParent() != null) {
                    if (l73Var.d) {
                        am.E2(f6aVar);
                    } else {
                        try {
                            l73Var.b.removeView(f6aVar);
                        } catch (Exception unused) {
                        }
                    }
                    b59 b59Var = l73Var.q;
                    if (b59Var != null) {
                        b59Var.run();
                        break;
                    }
                }
                break;
        }
    }
}

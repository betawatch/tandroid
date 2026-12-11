// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class o39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s39 b;

    public /* synthetic */ o39(s39 s39Var, byte b) {
        this.a = b;
        this.b = s39Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s39 s39Var = this.b;
        switch (b) {
            case 0:
                if (!s39Var.T && !s39Var.S) {
                    s39Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!s39Var.T && !s39Var.S) {
                    em0.d(s39Var.F, s39Var.h);
                    s39Var.G.d();
                    tzc tzcVar = s39Var.r;
                    o39 o39Var = new o39(s39Var, (byte) 0);
                    nzc nzcVar = tzcVar.E;
                    if (nzcVar == null) {
                        o39Var.run();
                        break;
                    } else if (nzcVar.b == null) {
                        nzcVar.d = o39Var;
                        break;
                    } else {
                        o39Var.run();
                        break;
                    }
                }
                break;
        }
    }
}

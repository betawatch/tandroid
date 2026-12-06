// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class b73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h73 b;

    public /* synthetic */ b73(h73 h73Var, byte b) {
        this.a = b;
        this.b = h73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h73 h73Var = this.b;
        switch (b) {
            case 0:
                h73Var.a.invalidate();
                break;
            default:
                ku kuVar = h73Var.c;
                if (kuVar.getParent() != null) {
                    if (h73Var.d) {
                        ul.D2(kuVar);
                    } else {
                        try {
                            h73Var.b.removeView(kuVar);
                        } catch (Exception unused) {
                        }
                    }
                    u79 u79Var = h73Var.q;
                    if (u79Var != null) {
                        u79Var.run();
                        break;
                    }
                }
                break;
        }
    }
}

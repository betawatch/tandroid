// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aa3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ga3 b;

    public /* synthetic */ aa3(ga3 ga3Var, byte b) {
        this.a = b;
        this.b = ga3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ga3 ga3Var = this.b;
        switch (b) {
            case 0:
                ga3Var.a.invalidate();
                break;
            default:
                wga wgaVar = ga3Var.c;
                if (wgaVar.getParent() != null) {
                    if (ga3Var.d) {
                        cn.F2(wgaVar);
                    } else {
                        try {
                            ga3Var.b.removeView(wgaVar);
                        } catch (Exception unused) {
                        }
                    }
                    h99 h99Var = ga3Var.q;
                    if (h99Var != null) {
                        h99Var.run();
                        break;
                    }
                }
                break;
        }
    }
}

// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p53 b;

    public /* synthetic */ j53(p53 p53Var, byte b) {
        this.a = b;
        this.b = p53Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p53 p53Var = this.b;
        switch (b) {
            case 0:
                p53Var.a.invalidate();
                break;
            default:
                st stVar = p53Var.c;
                if (stVar.getParent() != null) {
                    if (p53Var.d) {
                        hl.C2(stVar);
                    } else {
                        try {
                            p53Var.b.removeView(stVar);
                        } catch (Exception unused) {
                        }
                    }
                    hk8 hk8Var = p53Var.q;
                    if (hk8Var != null) {
                        hk8Var.run();
                        break;
                    }
                }
                break;
        }
    }
}

// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class no1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ py b;

    public /* synthetic */ no1(py pyVar, byte b) {
        this.a = b;
        this.b = pyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        py pyVar = this.b;
        switch (b) {
            case 0:
                hl.F3(pyVar);
                break;
            default:
                ik8 ik8Var = (ik8) pyVar.g2;
                fc2 fc2Var = ik8Var.n;
                if (fc2Var != null && fc2Var.getDelegate() != null) {
                    ik8Var.n.getDelegate().l1(ik8Var.n, false);
                    break;
                }
                break;
        }
    }
}

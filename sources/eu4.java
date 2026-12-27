// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class eu4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lu4 b;

    public /* synthetic */ eu4(lu4 lu4Var, byte b) {
        this.a = b;
        this.b = lu4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lu4 lu4Var = this.b;
        switch (b) {
            case 0:
                lu4Var.t();
                if (lu4Var.b.g()) {
                    an.i3(this, 500L);
                    break;
                }
                break;
            default:
                if (!lu4Var.b.A()) {
                    lu4Var.y = false;
                    lu4Var.q(false);
                    lu4Var.A = false;
                    break;
                } else {
                    an.i3(this, 1500L);
                    break;
                }
        }
    }
}

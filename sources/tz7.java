// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k08 b;
    public final /* synthetic */ l08 c;

    public /* synthetic */ tz7(k08 k08Var, l08 l08Var, byte b) {
        this.a = b;
        this.b = k08Var;
        this.c = l08Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l08 l08Var = this.c;
        k08 k08Var = this.b;
        switch (b) {
            case 0:
                k08Var.F0(l08Var.g);
                break;
            case 1:
                k08Var.F0(l08Var.h);
                break;
            case 2:
                k08Var.F0(l08Var.d);
                break;
            default:
                k08Var.getClass();
                if (!l08Var.j) {
                    l08Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        f08 f08Var = k08Var.b[i].h;
                        if (f08Var != null) {
                            f08Var.j3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}

// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k08 b;
    public final /* synthetic */ int c;

    public /* synthetic */ jz7(k08 k08Var, int i, byte b) {
        this.a = b;
        this.b = k08Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f08 f08Var;
        byte b = this.a;
        int i = this.c;
        k08 k08Var = this.b;
        switch (b) {
            case 0:
                k08Var.e2(i);
                break;
            case 1:
                if (!k08Var.h && (f08Var = k08Var.b[i].h) != null) {
                    f08Var.post(new jz7(k08Var, i, (byte) 2));
                    break;
                }
                break;
            case 2:
                k08Var.H1(i);
                break;
            case 3:
                k08Var.J1(i);
                k08Var.H1(i);
                k08Var.e2(i);
                break;
            default:
                k08Var.J1(i);
                k08Var.H1(i);
                k08Var.m2();
                k08Var.j2(i, false);
                break;
        }
    }
}

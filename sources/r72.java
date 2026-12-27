// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z72 b;
    public final /* synthetic */ xv5 c;

    public /* synthetic */ r72(z72 z72Var, xv5 xv5Var, byte b) {
        this.a = b;
        this.b = z72Var;
        this.c = xv5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xv5 xv5Var = this.c;
        z72 z72Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((iq2) xv5Var).t();
                } catch (Exception unused) {
                }
                an.h3(new r72(z72Var, xv5Var, (byte) 1));
                break;
            default:
                z72Var.j0(xv5Var);
                break;
        }
    }
}

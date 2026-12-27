// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ij4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ij4(qj4 qj4Var, int i, byte b) {
        this.a = b;
        this.b = qj4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        qj4 qj4Var = this.b;
        switch (b) {
            case 0:
                ek4 ek4Var = qj4Var.h0;
                if (ek4Var != null) {
                    ek4Var.b(qj4Var, i);
                }
                qj4Var.g();
                break;
            case 1:
                qj4Var.G0.add(Integer.valueOf(i));
                break;
            case 2:
                qj4Var.G0.remove(Integer.valueOf(i));
                break;
            default:
                qj4Var.G0.remove(Integer.valueOf(i));
                break;
        }
    }
}

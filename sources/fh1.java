// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh1 b;

    public /* synthetic */ fh1(hh1 hh1Var, byte b) {
        this.a = b;
        this.b = hh1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hh1 hh1Var = this.b;
        switch (b) {
            case 0:
                gh1 gh1Var = hh1Var.a;
                if (gh1Var != null) {
                    gh1Var.d.requestFocus();
                    an.J3(hh1Var.a.d);
                    break;
                }
                break;
            default:
                hh1Var.h0();
                break;
        }
    }
}

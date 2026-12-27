// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c32 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s42 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ c32(s42 s42Var, boolean z, byte b) {
        this.a = b;
        this.b = s42Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        s42 s42Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    s42Var.F0.setVisibility(8);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    s42Var.H0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    s42Var.getClass();
                    break;
                } else {
                    s42Var.E2.setVisibility(4);
                    break;
                }
        }
    }
}

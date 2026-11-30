// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k02 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s12 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ k02(s12 s12Var, boolean z, byte b) {
        this.a = b;
        this.b = s12Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        s12 s12Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    s12Var.Z2.setVisibility(8);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    s12Var.v1.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (!z) {
                    s12Var.x1.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    s12Var.getClass();
                    break;
                } else {
                    s12Var.u3.setVisibility(4);
                    break;
                }
        }
    }
}

// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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

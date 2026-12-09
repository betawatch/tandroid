// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u25 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ s25(u25 u25Var, boolean z, byte b) {
        this.a = b;
        this.b = u25Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        u25 u25Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    u25Var.H.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    u25Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}

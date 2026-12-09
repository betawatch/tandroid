// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p12 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f32 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ p12(f32 f32Var, boolean z, byte b) {
        this.a = b;
        this.b = f32Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        f32 f32Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    f32Var.C0.setVisibility(8);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    f32Var.E0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    f32Var.getClass();
                    break;
                } else {
                    f32Var.B2.setVisibility(4);
                    break;
                }
        }
    }
}

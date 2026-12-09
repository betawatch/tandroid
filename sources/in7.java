// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class in7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kn7 b;

    public /* synthetic */ in7(kn7 kn7Var, byte b) {
        this.a = b;
        this.b = kn7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kn7 kn7Var = this.b;
        switch (b) {
            case 0:
                kn7Var.z();
                break;
            case 1:
                kn7Var.a();
                break;
            default:
                kn7Var.o(true);
                break;
        }
    }
}

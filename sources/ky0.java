// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ky0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gua b;

    public /* synthetic */ ky0(gua guaVar, byte b) {
        this.a = b;
        this.b = guaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gua guaVar = this.b;
        switch (b) {
            case 0:
                guaVar.a(true);
                break;
            case 1:
                guaVar.a(true);
                break;
            case 2:
                guaVar.a(true);
                break;
            case 3:
                if (!guaVar.I && guaVar.W) {
                    guaVar.c();
                    break;
                }
                break;
            default:
                guaVar.a(true);
                break;
        }
    }
}

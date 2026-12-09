// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kk0 b;

    public /* synthetic */ bk0(kk0 kk0Var, byte b) {
        this.a = b;
        this.b = kk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kk0 kk0Var = this.b;
        switch (b) {
            case 0:
                vk0 vk0Var = kk0Var.m0;
                j2e j2eVar = vk0Var.c;
                if (j2eVar == null) {
                    j2eVar = new sk0();
                    vk0Var.c = j2eVar;
                }
                j2eVar.b();
                break;
            default:
                kk0Var.m0.u = false;
                break;
        }
    }
}

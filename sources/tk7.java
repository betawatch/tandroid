// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class tk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk7 b;

    public /* synthetic */ tk7(vk7 vk7Var, byte b) {
        this.a = b;
        this.b = vk7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vk7 vk7Var = this.b;
        switch (b) {
            case 0:
                vk7Var.A();
                break;
            case 1:
                vk7Var.a();
                break;
            default:
                vk7Var.p(true);
                break;
        }
    }
}

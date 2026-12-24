// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
                i7e i7eVar = vk0Var.c;
                if (i7eVar == null) {
                    i7eVar = new sk0();
                    vk0Var.c = i7eVar;
                }
                i7eVar.b();
                break;
            default:
                kk0Var.m0.u = false;
                break;
        }
    }
}

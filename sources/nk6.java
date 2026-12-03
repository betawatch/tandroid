// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ nk6(vk6 vk6Var, int i, byte b) {
        this.a = b;
        this.b = vk6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        vk6 vk6Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new nk6(vk6Var, i, (byte) 1));
                break;
            case 1:
                vk6Var.z(i);
                break;
            default:
                vk6Var.f.f[i].E(1.0f);
                break;
        }
    }
}

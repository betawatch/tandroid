// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk3 b;

    public /* synthetic */ rk3(vk3 vk3Var, byte b) {
        this.a = b;
        this.b = vk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vk3 vk3Var = this.b;
        switch (b) {
            case 0:
                vk3Var.X(false);
                break;
            default:
                vk3Var.O(true);
                break;
        }
    }
}

// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nk8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk8 b;

    public /* synthetic */ nk8(vk8 vk8Var, boolean z) {
        this.a = (byte) 0;
        this.b = vk8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vk8 vk8Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new nk8(vk8Var, (byte) 3));
                bd2 bd2Var = vk8Var.M;
                if (bd2Var != null) {
                    bd2Var.setVisibility(0);
                    bd2 bd2Var2 = vk8Var.M;
                    bd2Var2.d6 = null;
                    bd2Var2.invalidate();
                }
                su1 su1Var = vk8Var.f0;
                if (su1Var != null) {
                    hm.c3(su1Var);
                    vk8Var.f0 = null;
                    break;
                }
                break;
            case 1:
                vk8Var.b(false);
                break;
            case 2:
                vk8Var.b(false);
                break;
            default:
                vk8Var.c();
                break;
        }
    }

    public /* synthetic */ nk8(vk8 vk8Var, byte b) {
        this.a = b;
        this.b = vk8Var;
    }
}

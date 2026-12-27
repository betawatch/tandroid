// default package

import java.util.Collections;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class qk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk0 b;

    public /* synthetic */ qk0(vk0 vk0Var, byte b) {
        this.a = b;
        this.b = vk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vk0 vk0Var = this.b;
        switch (b) {
            case 0:
                vk0Var.getClass();
                try {
                    vk0Var.o(Collections.singletonList(vk0.k), new rk0(vk0Var, (byte) 0));
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            default:
                vk0Var.q();
                break;
        }
    }
}

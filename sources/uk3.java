// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk3 b;

    public /* synthetic */ uk3(vk3 vk3Var, byte b) {
        this.a = b;
        this.b = vk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vk3 vk3Var = this.b;
        switch (b) {
            case 0:
                vk3Var.c = false;
                vk3Var.b.run();
                ArrayList arrayList = vk3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - vk3Var.f > 3600000) {
                    arrayList.clear();
                    vk3Var.e = false;
                    vk3Var.g = null;
                    vk3Var.a();
                    break;
                }
                break;
            default:
                vk3Var.i = false;
                break;
        }
    }
}

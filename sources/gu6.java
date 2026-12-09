// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class gu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hu6 b;

    public /* synthetic */ gu6(hu6 hu6Var, byte b) {
        this.a = b;
        this.b = hu6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hu6 hu6Var = this.b;
        switch (b) {
            case 0:
                hu6Var.d();
                bm.f3(new gu6(hu6Var, (byte) 1));
                break;
            default:
                hu6Var.X = false;
                hu6Var.Y = false;
                hu6Var.Z = null;
                ArrayList arrayList = hu6Var.a0;
                hu6Var.a0 = null;
                if (arrayList != null) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((Runnable) arrayList.get(i)).run();
                    }
                    break;
                }
                break;
        }
    }
}

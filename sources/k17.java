// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class k17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l17 b;

    public /* synthetic */ k17(l17 l17Var, byte b) {
        this.a = b;
        this.b = l17Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l17 l17Var = this.b;
        switch (b) {
            case 0:
                l17Var.d();
                cn.g3(new k17(l17Var, (byte) 1));
                break;
            default:
                l17Var.X = false;
                l17Var.Y = false;
                l17Var.Z = null;
                ArrayList arrayList = l17Var.a0;
                l17Var.a0 = null;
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

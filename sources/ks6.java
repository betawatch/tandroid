// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ks6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ls6 b;

    public /* synthetic */ ks6(ls6 ls6Var, byte b) {
        this.a = b;
        this.b = ls6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ls6 ls6Var = this.b;
        switch (b) {
            case 0:
                ls6Var.d();
                ol.d3(new ks6(ls6Var, (byte) 1));
                break;
            default:
                ls6Var.X = false;
                ls6Var.Y = false;
                ls6Var.Z = null;
                ArrayList arrayList = ls6Var.a0;
                ls6Var.a0 = null;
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

// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t17 b;

    public /* synthetic */ s17(t17 t17Var, byte b) {
        this.a = b;
        this.b = t17Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t17 t17Var = this.b;
        switch (b) {
            case 0:
                t17Var.d();
                an.h3(new s17(t17Var, (byte) 1));
                break;
            default:
                t17Var.X = false;
                t17Var.Y = false;
                t17Var.Z = null;
                ArrayList arrayList = t17Var.a0;
                t17Var.a0 = null;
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

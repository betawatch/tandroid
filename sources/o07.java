// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class o07 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p07 b;

    public /* synthetic */ o07(p07 p07Var, byte b) {
        this.a = b;
        this.b = p07Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p07 p07Var = this.b;
        switch (b) {
            case 0:
                p07Var.d();
                cm.f3(new o07(p07Var, (byte) 1));
                break;
            default:
                p07Var.X = false;
                p07Var.Y = false;
                p07Var.Z = null;
                ArrayList arrayList = p07Var.a0;
                p07Var.a0 = null;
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

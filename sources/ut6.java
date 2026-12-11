// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ut6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vt6 b;

    public /* synthetic */ ut6(vt6 vt6Var, byte b) {
        this.a = b;
        this.b = vt6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vt6 vt6Var = this.b;
        switch (b) {
            case 0:
                vt6Var.d();
                am.f3(new ut6(vt6Var, (byte) 1));
                break;
            default:
                vt6Var.X = false;
                vt6Var.Y = false;
                vt6Var.Z = null;
                ArrayList arrayList = vt6Var.a0;
                vt6Var.a0 = null;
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

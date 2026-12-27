// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f17 b;

    public /* synthetic */ e17(f17 f17Var, byte b) {
        this.a = b;
        this.b = f17Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f17 f17Var = this.b;
        switch (b) {
            case 0:
                f17Var.d();
                an.h3(new e17(f17Var, (byte) 1));
                break;
            default:
                f17Var.X = false;
                f17Var.Y = false;
                f17Var.Z = null;
                ArrayList arrayList = f17Var.a0;
                f17Var.a0 = null;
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

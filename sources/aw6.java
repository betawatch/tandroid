// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class aw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw6 b;

    public /* synthetic */ aw6(bw6 bw6Var, byte b) {
        this.a = b;
        this.b = bw6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bw6 bw6Var = this.b;
        switch (b) {
            case 0:
                bw6Var.d();
                nm.h3(new aw6(bw6Var, (byte) 1));
                break;
            default:
                bw6Var.X = false;
                bw6Var.Y = false;
                bw6Var.Z = null;
                ArrayList arrayList = bw6Var.a0;
                bw6Var.a0 = null;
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

// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lq6 b;

    public /* synthetic */ kq6(lq6 lq6Var, byte b) {
        this.a = b;
        this.b = lq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lq6 lq6Var = this.b;
        switch (b) {
            case 0:
                lq6Var.d();
                hm.c3(new kq6(lq6Var, (byte) 1));
                break;
            default:
                lq6Var.X = false;
                lq6Var.Y = false;
                lq6Var.Z = null;
                ArrayList arrayList = lq6Var.a0;
                lq6Var.a0 = null;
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

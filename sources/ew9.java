// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class ew9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw9 b;

    public /* synthetic */ ew9(gw9 gw9Var, byte b) {
        this.a = b;
        this.b = gw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gw9 gw9Var = this.b;
        switch (b) {
            case 0:
                gw9Var.o = false;
                gw9Var.l = false;
                break;
            case 1:
                gw9Var.o = false;
                break;
            case 2:
                gw9Var.k();
                break;
            case 3:
                gw9Var.g(false);
                break;
            default:
                if (!gw9Var.o) {
                    gw9Var.o = true;
                    ArrayList arrayList = new ArrayList(gw9Var.j);
                    nh7 a0 = nh7.a0(gw9Var.a);
                    a0.a.c(new cu9((Object) gw9Var, (Object) a0, (Object) arrayList, (byte) 1));
                    break;
                }
                break;
        }
    }
}

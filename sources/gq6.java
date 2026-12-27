// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class gq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lq6 b;
    public final /* synthetic */ kq6 c;

    public /* synthetic */ gq6(lq6 lq6Var, kq6 kq6Var, byte b) {
        this.a = b;
        this.b = lq6Var;
        this.c = kq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kq6 kq6Var = this.c;
        lq6 lq6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = lq6Var.M;
                arrayList.remove(kq6Var);
                lq6Var.N.l(kq6Var.a);
                if (arrayList.isEmpty()) {
                    lq6.s();
                }
                e38.e().k(e38.M4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = lq6Var.M;
                arrayList2.remove(kq6Var);
                lq6Var.N.l(kq6Var.a);
                if (arrayList2.isEmpty()) {
                    lq6.s();
                }
                e38.e().k(e38.M4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = lq6Var.M;
                arrayList3.remove(kq6Var);
                lq6Var.N.l(kq6Var.a);
                if (arrayList3.isEmpty()) {
                    lq6.s();
                }
                e38.e().k(e38.M4, new Object[0]);
                break;
        }
    }
}

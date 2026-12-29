// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class uk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk6 b;
    public final /* synthetic */ yk6 c;

    public /* synthetic */ uk6(zk6 zk6Var, yk6 yk6Var, byte b) {
        this.a = b;
        this.b = zk6Var;
        this.c = yk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yk6 yk6Var = this.c;
        zk6 zk6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = zk6Var.M;
                arrayList.remove(yk6Var);
                zk6Var.N.l(yk6Var.a);
                if (arrayList.isEmpty()) {
                    zk6.s();
                }
                ex7.e().k(ex7.M4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = zk6Var.M;
                arrayList2.remove(yk6Var);
                zk6Var.N.l(yk6Var.a);
                if (arrayList2.isEmpty()) {
                    zk6.s();
                }
                ex7.e().k(ex7.M4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = zk6Var.M;
                arrayList3.remove(yk6Var);
                zk6Var.N.l(yk6Var.a);
                if (arrayList3.isEmpty()) {
                    zk6.s();
                }
                ex7.e().k(ex7.M4, new Object[0]);
                break;
        }
    }
}

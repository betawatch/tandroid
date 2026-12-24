// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class nq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sq6 b;
    public final /* synthetic */ rq6 c;

    public /* synthetic */ nq6(sq6 sq6Var, rq6 rq6Var, byte b) {
        this.a = b;
        this.b = sq6Var;
        this.c = rq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rq6 rq6Var = this.c;
        sq6 sq6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = sq6Var.M;
                arrayList.remove(rq6Var);
                sq6Var.N.l(rq6Var.a);
                if (arrayList.isEmpty()) {
                    sq6.s();
                }
                j38.e().k(j38.M4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = sq6Var.M;
                arrayList2.remove(rq6Var);
                sq6Var.N.l(rq6Var.a);
                if (arrayList2.isEmpty()) {
                    sq6.s();
                }
                j38.e().k(j38.M4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = sq6Var.M;
                arrayList3.remove(rq6Var);
                sq6Var.N.l(rq6Var.a);
                if (arrayList3.isEmpty()) {
                    sq6.s();
                }
                j38.e().k(j38.M4, new Object[0]);
                break;
        }
    }
}

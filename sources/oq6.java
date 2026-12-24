// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sq6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ oq6(sq6 sq6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = sq6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        sq6 sq6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = sq6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    rq6 rq6Var = (rq6) arrayList2.get(i);
                    sq6Var.a.k(rq6Var.a, rq6Var);
                }
                cn.g3(new oq6(sq6Var, arrayList, (byte) 1));
                break;
            default:
                sq6Var.M.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    rq6 rq6Var2 = (rq6) arrayList.get(i2);
                    sq6Var.N.k(rq6Var2.a, rq6Var2);
                }
                sq6.q();
                j38.e().k(j38.M4, new Object[0]);
                break;
        }
    }
}

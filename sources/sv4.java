// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class sv4 implements lx2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sv4(ix2 ix2Var, jx2 jx2Var) {
        this.a = (byte) 3;
        this.b = jx2Var;
    }

    @Override // lx2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                tv4 tv4Var = (tv4) obj;
                if (tv4Var == null) {
                    tv4Var = new tv4(-3);
                }
                ((yk2) this.b).Y(tv4Var);
                return;
            case 1:
                tv4 tv4Var2 = (tv4) obj;
                synchronized (uv4.c) {
                    j3b j3bVar = uv4.d;
                    ArrayList arrayList = (ArrayList) j3bVar.get((String) this.b);
                    if (arrayList == null) {
                        return;
                    }
                    j3bVar.remove((String) this.b);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((lx2) arrayList.get(i)).accept(tv4Var2);
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((xj0) ((xh0) this.b).b).b((bk0) obj, arrayList2);
                return;
            default:
                ((jx2) this.b).d((bk0) obj);
                return;
        }
    }

    public /* synthetic */ sv4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

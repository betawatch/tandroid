// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uk5 extends x4f {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ xk5 c;

    public uk5(xk5 xk5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = xk5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // x4f
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // x4f
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        xk5 xk5Var = this.c;
        if (i < size && i2 < xk5Var.e.size()) {
            return ((cg2) arrayList.get(i)).equals(xk5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = xk5Var.e;
        ArrayList arrayList3 = xk5Var.e;
        ArrayList arrayList4 = xk5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return ug7.C1((i < arrayList.size() ? ((cg2) arrayList.get(i)).a : (TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == ug7.C1((i2 < arrayList3.size() ? ((cg2) arrayList3.get(i2)).a : (TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
        }
        return ug7.C1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == ug7.C1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
    }

    @Override // x4f
    public final int c() {
        xk5 xk5Var = this.c;
        return xk5Var.f.size() + xk5Var.e.size();
    }

    @Override // x4f
    public final int d() {
        return this.b.size() + this.a.size();
    }
}

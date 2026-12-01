// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nc5 extends soe {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ qc5 c;

    public nc5(qc5 qc5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = qc5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // soe
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // soe
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        qc5 qc5Var = this.c;
        if (i < size && i2 < qc5Var.e.size()) {
            return ((zd2) arrayList.get(i)).equals(qc5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = qc5Var.e;
        ArrayList arrayList3 = qc5Var.e;
        ArrayList arrayList4 = qc5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return a87.B1((i < arrayList.size() ? ((zd2) arrayList.get(i)).a : (TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == a87.B1((i2 < arrayList3.size() ? ((zd2) arrayList3.get(i2)).a : (TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
        }
        return a87.B1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == a87.B1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
    }

    @Override // soe
    public final int c() {
        qc5 qc5Var = this.c;
        return qc5Var.f.size() + qc5Var.e.size();
    }

    @Override // soe
    public final int d() {
        return this.b.size() + this.a.size();
    }
}

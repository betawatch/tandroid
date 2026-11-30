// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ka5 extends nle {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ na5 c;

    public ka5(na5 na5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = na5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // nle
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // nle
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        na5 na5Var = this.c;
        if (i < size && i2 < na5Var.e.size()) {
            return ((ed2) arrayList.get(i)).equals(na5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = na5Var.e;
        ArrayList arrayList3 = na5Var.e;
        ArrayList arrayList4 = na5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return y57.B1((i < arrayList.size() ? ((ed2) arrayList.get(i)).a : (TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == y57.B1((i2 < arrayList3.size() ? ((ed2) arrayList3.get(i2)).a : (TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
        }
        return y57.B1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == y57.B1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
    }

    @Override // nle
    public final int c() {
        na5 na5Var = this.c;
        return na5Var.f.size() + na5Var.e.size();
    }

    @Override // nle
    public final int d() {
        return this.b.size() + this.a.size();
    }
}

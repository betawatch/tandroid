// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class id5 extends rpe {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ ld5 c;

    public id5(ld5 ld5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = ld5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // rpe
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // rpe
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        ld5 ld5Var = this.c;
        if (i < size && i2 < ld5Var.e.size()) {
            return ((ne2) arrayList.get(i)).equals(ld5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = ld5Var.e;
        ArrayList arrayList3 = ld5Var.e;
        ArrayList arrayList4 = ld5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return u87.C1((i < arrayList.size() ? ((ne2) arrayList.get(i)).a : (TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == u87.C1((i2 < arrayList3.size() ? ((ne2) arrayList3.get(i2)).a : (TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
        }
        return u87.C1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == u87.C1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
    }

    @Override // rpe
    public final int c() {
        ld5 ld5Var = this.c;
        return ld5Var.f.size() + ld5Var.e.size();
    }

    @Override // rpe
    public final int d() {
        return this.b.size() + this.a.size();
    }
}

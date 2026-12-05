// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qd5 extends hre {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ td5 c;

    public qd5(td5 td5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = td5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // hre
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // hre
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        td5 td5Var = this.c;
        if (i < size && i2 < td5Var.e.size()) {
            return ((me2) arrayList.get(i)).equals(td5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = td5Var.e;
        ArrayList arrayList3 = td5Var.e;
        ArrayList arrayList4 = td5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return e97.C1((i < arrayList.size() ? ((me2) arrayList.get(i)).a : (TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == e97.C1((i2 < arrayList3.size() ? ((me2) arrayList3.get(i2)).a : (TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
        }
        return e97.C1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == e97.C1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
    }

    @Override // hre
    public final int c() {
        td5 td5Var = this.c;
        return td5Var.f.size() + td5Var.e.size();
    }

    @Override // hre
    public final int d() {
        return this.b.size() + this.a.size();
    }
}

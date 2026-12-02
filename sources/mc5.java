// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class mc5 extends toe {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ pc5 c;

    public mc5(pc5 pc5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = pc5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // toe
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // toe
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        pc5 pc5Var = this.c;
        if (i < size && i2 < pc5Var.e.size()) {
            return ((zd2) arrayList.get(i)).equals(pc5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = pc5Var.e;
        ArrayList arrayList3 = pc5Var.e;
        ArrayList arrayList4 = pc5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return z77.B1((i < arrayList.size() ? ((zd2) arrayList.get(i)).a : (TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == z77.B1((i2 < arrayList3.size() ? ((zd2) arrayList3.get(i2)).a : (TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
        }
        return z77.B1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == z77.B1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
    }

    @Override // toe
    public final int c() {
        pc5 pc5Var = this.c;
        return pc5Var.f.size() + pc5Var.e.size();
    }

    @Override // toe
    public final int d() {
        return this.b.size() + this.a.size();
    }
}

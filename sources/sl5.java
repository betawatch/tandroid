// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sl5 extends uqg {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ vl5 c;

    public sl5(vl5 vl5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = vl5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // uqg
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // uqg
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        vl5 vl5Var = this.c;
        if (i < size && i2 < vl5Var.e.size()) {
            return ((xg2) arrayList.get(i)).equals(vl5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = vl5Var.e;
        ArrayList arrayList3 = vl5Var.e;
        ArrayList arrayList4 = vl5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return vh7.F1((i < arrayList.size() ? ((xg2) arrayList.get(i)).a : (TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == vh7.F1((i2 < arrayList3.size() ? ((xg2) arrayList3.get(i2)).a : (TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
        }
        return vh7.F1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == vh7.F1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
    }

    @Override // uqg
    public final int c() {
        vl5 vl5Var = this.c;
        return vl5Var.f.size() + vl5Var.e.size();
    }

    @Override // uqg
    public final int d() {
        return this.b.size() + this.a.size();
    }
}

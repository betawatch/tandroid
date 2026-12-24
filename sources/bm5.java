// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bm5 extends k7f {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ em5 c;

    public bm5(em5 em5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = em5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // k7f
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // k7f
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        em5 em5Var = this.c;
        if (i < size && i2 < em5Var.e.size()) {
            return ((gh2) arrayList.get(i)).equals(em5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = em5Var.e;
        ArrayList arrayList3 = em5Var.e;
        ArrayList arrayList4 = em5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return fi7.F1((i < arrayList.size() ? ((gh2) arrayList.get(i)).a : (TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == fi7.F1((i2 < arrayList3.size() ? ((gh2) arrayList3.get(i2)).a : (TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
        }
        return fi7.F1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == fi7.F1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
    }

    @Override // k7f
    public final int c() {
        em5 em5Var = this.c;
        return em5Var.f.size() + em5Var.e.size();
    }

    @Override // k7f
    public final int d() {
        return this.b.size() + this.a.size();
    }
}

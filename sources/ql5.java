// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ql5 extends jpg {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ tl5 c;

    public ql5(tl5 tl5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = tl5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // jpg
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // jpg
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        tl5 tl5Var = this.c;
        if (i < size && i2 < tl5Var.e.size()) {
            return ((wg2) arrayList.get(i)).equals(tl5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = tl5Var.e;
        ArrayList arrayList3 = tl5Var.e;
        ArrayList arrayList4 = tl5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return hh7.F1((i < arrayList.size() ? ((wg2) arrayList.get(i)).a : (TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == hh7.F1((i2 < arrayList3.size() ? ((wg2) arrayList3.get(i2)).a : (TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
        }
        return hh7.F1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == hh7.F1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
    }

    @Override // jpg
    public final int c() {
        tl5 tl5Var = this.c;
        return tl5Var.f.size() + tl5Var.e.size();
    }

    @Override // jpg
    public final int d() {
        return this.b.size() + this.a.size();
    }
}

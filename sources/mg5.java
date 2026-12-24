// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class mg5 extends hxe {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ pg5 c;

    public mg5(pg5 pg5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = pg5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // hxe
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // hxe
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        pg5 pg5Var = this.c;
        if (i < size && i2 < pg5Var.e.size()) {
            return ((af2) arrayList.get(i)).equals(pg5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = pg5Var.e;
        ArrayList arrayList3 = pg5Var.e;
        ArrayList arrayList4 = pg5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return fc7.F1((i < arrayList.size() ? ((af2) arrayList.get(i)).a : (TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == fc7.F1((i2 < arrayList3.size() ? ((af2) arrayList3.get(i2)).a : (TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
        }
        return fc7.F1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == fc7.F1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
    }

    @Override // hxe
    public final int c() {
        pg5 pg5Var = this.c;
        return pg5Var.f.size() + pg5Var.e.size();
    }

    @Override // hxe
    public final int d() {
        return this.b.size() + this.a.size();
    }
}

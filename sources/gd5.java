// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gd5 extends rpe {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ jd5 c;

    public gd5(jd5 jd5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = jd5Var;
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
        jd5 jd5Var = this.c;
        if (i < size && i2 < jd5Var.e.size()) {
            return ((me2) arrayList.get(i)).equals(jd5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = jd5Var.e;
        ArrayList arrayList3 = jd5Var.e;
        ArrayList arrayList4 = jd5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return s87.B1((i < arrayList.size() ? ((me2) arrayList.get(i)).a : (TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == s87.B1((i2 < arrayList3.size() ? ((me2) arrayList3.get(i2)).a : (TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
        }
        return s87.B1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == s87.B1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
    }

    @Override // rpe
    public final int c() {
        jd5 jd5Var = this.c;
        return jd5Var.f.size() + jd5Var.e.size();
    }

    @Override // rpe
    public final int d() {
        return this.b.size() + this.a.size();
    }
}

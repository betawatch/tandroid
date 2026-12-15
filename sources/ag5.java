// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ag5 extends fue {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ dg5 c;

    public ag5(dg5 dg5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = dg5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // fue
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // fue
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        dg5 dg5Var = this.c;
        if (i < size && i2 < dg5Var.e.size()) {
            return ((af2) arrayList.get(i)).equals(dg5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = dg5Var.e;
        ArrayList arrayList3 = dg5Var.e;
        ArrayList arrayList4 = dg5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return db7.C1((i < arrayList.size() ? ((af2) arrayList.get(i)).a : (TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == db7.C1((i2 < arrayList3.size() ? ((af2) arrayList3.get(i2)).a : (TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
        }
        return db7.C1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == db7.C1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
    }

    @Override // fue
    public final int c() {
        dg5 dg5Var = this.c;
        return dg5Var.f.size() + dg5Var.e.size();
    }

    @Override // fue
    public final int d() {
        return this.b.size() + this.a.size();
    }
}

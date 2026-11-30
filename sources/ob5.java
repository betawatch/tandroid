// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ob5 extends lne {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ rb5 c;

    public ob5(rb5 rb5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = rb5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // lne
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // lne
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        rb5 rb5Var = this.c;
        if (i < size && i2 < rb5Var.e.size()) {
            return ((fd2) arrayList.get(i)).equals(rb5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = rb5Var.e;
        ArrayList arrayList3 = rb5Var.e;
        ArrayList arrayList4 = rb5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return a77.B1((i < arrayList.size() ? ((fd2) arrayList.get(i)).a : (TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == a77.B1((i2 < arrayList3.size() ? ((fd2) arrayList3.get(i2)).a : (TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
        }
        return a77.B1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == a77.B1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
    }

    @Override // lne
    public final int c() {
        rb5 rb5Var = this.c;
        return rb5Var.f.size() + rb5Var.e.size();
    }

    @Override // lne
    public final int d() {
        return this.b.size() + this.a.size();
    }
}

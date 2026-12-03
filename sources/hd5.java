// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class hd5 extends spe {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ kd5 c;

    public hd5(kd5 kd5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = kd5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // spe
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // spe
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        kd5 kd5Var = this.c;
        if (i < size && i2 < kd5Var.e.size()) {
            return ((me2) arrayList.get(i)).equals(kd5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = kd5Var.e;
        ArrayList arrayList3 = kd5Var.e;
        ArrayList arrayList4 = kd5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return t87.B1((i < arrayList.size() ? ((me2) arrayList.get(i)).a : (TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == t87.B1((i2 < arrayList3.size() ? ((me2) arrayList3.get(i2)).a : (TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
        }
        return t87.B1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == t87.B1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
    }

    @Override // spe
    public final int c() {
        kd5 kd5Var = this.c;
        return kd5Var.f.size() + kd5Var.e.size();
    }

    @Override // spe
    public final int d() {
        return this.b.size() + this.a.size();
    }
}

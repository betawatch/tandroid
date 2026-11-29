// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gb5 extends eme {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ jb5 c;

    public gb5(jb5 jb5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = jb5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // eme
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // eme
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        jb5 jb5Var = this.c;
        if (i < size && i2 < jb5Var.e.size()) {
            return ((ce2) arrayList.get(i)).equals(jb5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = jb5Var.e;
        ArrayList arrayList3 = jb5Var.e;
        ArrayList arrayList4 = jb5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return s67.B1((i < arrayList.size() ? ((ce2) arrayList.get(i)).a : (TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == s67.B1((i2 < arrayList3.size() ? ((ce2) arrayList3.get(i2)).a : (TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
        }
        return s67.B1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == s67.B1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
    }

    @Override // eme
    public final int c() {
        jb5 jb5Var = this.c;
        return jb5Var.f.size() + jb5Var.e.size();
    }

    @Override // eme
    public final int d() {
        return this.b.size() + this.a.size();
    }
}

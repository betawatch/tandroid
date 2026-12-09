// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class af5 extends fse {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ df5 c;

    public af5(df5 df5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = df5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // fse
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // fse
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        df5 df5Var = this.c;
        if (i < size && i2 < df5Var.e.size()) {
            return ((ve2) arrayList.get(i)).equals(df5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = df5Var.e;
        ArrayList arrayList3 = df5Var.e;
        ArrayList arrayList4 = df5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return pa7.C1((i < arrayList.size() ? ((ve2) arrayList.get(i)).a : (TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == pa7.C1((i2 < arrayList3.size() ? ((ve2) arrayList3.get(i2)).a : (TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
        }
        return pa7.C1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == pa7.C1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
    }

    @Override // fse
    public final int c() {
        df5 df5Var = this.c;
        return df5Var.f.size() + df5Var.e.size();
    }

    @Override // fse
    public final int d() {
        return this.b.size() + this.a.size();
    }
}

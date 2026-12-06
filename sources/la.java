// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class la extends mre {
    public final /* synthetic */ byte a = 0;
    public ArrayList b;
    public ArrayList c;

    public la(ArrayList arrayList, ArrayList arrayList2) {
        this.b = arrayList;
        this.c = arrayList2;
    }

    @Override // mre
    public final boolean a(int i, int i2) {
        switch (this.a) {
            case 0:
                ma maVar = (ma) this.b.get(i);
                ma maVar2 = (ma) this.c.get(i2);
                if (maVar.a != maVar2.a) {
                    return false;
                }
                return maVar.a(maVar2);
            default:
                return true;
        }
    }

    @Override // mre
    public final boolean b(int i, int i2) {
        switch (this.a) {
            case 0:
                ma maVar = (ma) this.b.get(i);
                ma maVar2 = (ma) this.c.get(i2);
                if (maVar.a == maVar2.a) {
                    return maVar.equals(maVar2);
                }
                return false;
            default:
                c8c c8cVar = (c8c) this.b.get(i);
                c8c c8cVar2 = (c8c) this.c.get(i2);
                return c8cVar.a == c8cVar2.a && Objects.equals(c8cVar.b, c8cVar2.b);
        }
    }

    @Override // mre
    public final int c() {
        switch (this.a) {
        }
        return this.c.size();
    }

    @Override // mre
    public final int d() {
        switch (this.a) {
        }
        return this.b.size();
    }

    public /* synthetic */ la() {
    }
}

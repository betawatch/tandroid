// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class la extends xre {
    public final /* synthetic */ byte a = 0;
    public ArrayList b;
    public ArrayList c;

    public la(ArrayList arrayList, ArrayList arrayList2) {
        this.b = arrayList;
        this.c = arrayList2;
    }

    @Override // xre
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

    @Override // xre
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
                p8c p8cVar = (p8c) this.b.get(i);
                p8c p8cVar2 = (p8c) this.c.get(i2);
                return p8cVar.a == p8cVar2.a && Objects.equals(p8cVar.b, p8cVar2.b);
        }
    }

    @Override // xre
    public final int c() {
        switch (this.a) {
        }
        return this.c.size();
    }

    @Override // xre
    public final int d() {
        switch (this.a) {
        }
        return this.b.size();
    }

    public /* synthetic */ la() {
    }
}

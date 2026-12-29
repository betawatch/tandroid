// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ka extends klh {
    public final /* synthetic */ byte a = 0;
    public ArrayList b;
    public ArrayList c;

    public ka(ArrayList arrayList, ArrayList arrayList2) {
        this.b = arrayList;
        this.c = arrayList2;
    }

    @Override // klh
    public final boolean a(int i, int i2) {
        switch (this.a) {
            case 0:
                la laVar = (la) this.b.get(i);
                la laVar2 = (la) this.c.get(i2);
                if (laVar.a != laVar2.a) {
                    return false;
                }
                return laVar.a(laVar2);
            default:
                return true;
        }
    }

    @Override // klh
    public final boolean b(int i, int i2) {
        switch (this.a) {
            case 0:
                la laVar = (la) this.b.get(i);
                la laVar2 = (la) this.c.get(i2);
                if (laVar.a == laVar2.a) {
                    return laVar.equals(laVar2);
                }
                return false;
            default:
                oye oyeVar = (oye) this.b.get(i);
                oye oyeVar2 = (oye) this.c.get(i2);
                return oyeVar.a == oyeVar2.a && Objects.equals(oyeVar.b, oyeVar2.b);
        }
    }

    @Override // klh
    public final int c() {
        switch (this.a) {
        }
        return this.c.size();
    }

    @Override // klh
    public final int d() {
        switch (this.a) {
        }
        return this.b.size();
    }

    public /* synthetic */ ka() {
    }
}

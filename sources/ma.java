// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ma extends hxe {
    public final /* synthetic */ byte a = 0;
    public ArrayList b;
    public ArrayList c;

    public ma(ArrayList arrayList, ArrayList arrayList2) {
        this.b = arrayList;
        this.c = arrayList2;
    }

    @Override // hxe
    public final boolean a(int i, int i2) {
        switch (this.a) {
            case 0:
                na naVar = (na) this.b.get(i);
                na naVar2 = (na) this.c.get(i2);
                if (naVar.a != naVar2.a) {
                    return false;
                }
                return naVar.a(naVar2);
            default:
                return true;
        }
    }

    @Override // hxe
    public final boolean b(int i, int i2) {
        switch (this.a) {
            case 0:
                na naVar = (na) this.b.get(i);
                na naVar2 = (na) this.c.get(i2);
                if (naVar.a == naVar2.a) {
                    return naVar.equals(naVar2);
                }
                return false;
            default:
                idc idcVar = (idc) this.b.get(i);
                idc idcVar2 = (idc) this.c.get(i2);
                return idcVar.a == idcVar2.a && Objects.equals(idcVar.b, idcVar2.b);
        }
    }

    @Override // hxe
    public final int c() {
        switch (this.a) {
        }
        return this.c.size();
    }

    @Override // hxe
    public final int d() {
        switch (this.a) {
        }
        return this.b.size();
    }

    public /* synthetic */ ma() {
    }
}

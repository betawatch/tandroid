// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ma extends x4f {
    public final /* synthetic */ byte a = 0;
    public ArrayList b;
    public ArrayList c;

    public ma(ArrayList arrayList, ArrayList arrayList2) {
        this.b = arrayList;
        this.c = arrayList2;
    }

    @Override // x4f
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

    @Override // x4f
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
                cjc cjcVar = (cjc) this.b.get(i);
                cjc cjcVar2 = (cjc) this.c.get(i2);
                return cjcVar.a == cjcVar2.a && Objects.equals(cjcVar.b, cjcVar2.b);
        }
    }

    @Override // x4f
    public final int c() {
        switch (this.a) {
        }
        return this.c.size();
    }

    @Override // x4f
    public final int d() {
        switch (this.a) {
        }
        return this.b.size();
    }

    public /* synthetic */ ma() {
    }
}

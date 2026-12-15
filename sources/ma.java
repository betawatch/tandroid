// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ma extends bue {
    public final /* synthetic */ byte a = 0;
    public ArrayList b;
    public ArrayList c;

    public ma(ArrayList arrayList, ArrayList arrayList2) {
        this.b = arrayList;
        this.c = arrayList2;
    }

    @Override // bue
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

    @Override // bue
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
                pac pacVar = (pac) this.b.get(i);
                pac pacVar2 = (pac) this.c.get(i2);
                return pacVar.a == pacVar2.a && Objects.equals(pacVar.b, pacVar2.b);
        }
    }

    @Override // bue
    public final int c() {
        switch (this.a) {
        }
        return this.c.size();
    }

    @Override // bue
    public final int d() {
        switch (this.a) {
        }
        return this.b.size();
    }

    public /* synthetic */ ma() {
    }
}

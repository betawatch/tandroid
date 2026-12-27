// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ma extends uqg {
    public final /* synthetic */ byte a = 0;
    public ArrayList b;
    public ArrayList c;

    public ma(ArrayList arrayList, ArrayList arrayList2) {
        this.b = arrayList;
        this.c = arrayList2;
    }

    @Override // uqg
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

    @Override // uqg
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
                k4e k4eVar = (k4e) this.b.get(i);
                k4e k4eVar2 = (k4e) this.c.get(i2);
                return k4eVar.a == k4eVar2.a && Objects.equals(k4eVar.b, k4eVar2.b);
        }
    }

    @Override // uqg
    public final int c() {
        switch (this.a) {
        }
        return this.c.size();
    }

    @Override // uqg
    public final int d() {
        switch (this.a) {
        }
        return this.b.size();
    }

    public /* synthetic */ ma() {
    }
}

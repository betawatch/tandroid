// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ma extends fse {
    public final /* synthetic */ byte a = 0;
    public ArrayList b;
    public ArrayList c;

    public ma(ArrayList arrayList, ArrayList arrayList2) {
        this.b = arrayList;
        this.c = arrayList2;
    }

    @Override // fse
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

    @Override // fse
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
                w8c w8cVar = (w8c) this.b.get(i);
                w8c w8cVar2 = (w8c) this.c.get(i2);
                return w8cVar.a == w8cVar2.a && Objects.equals(w8cVar.b, w8cVar2.b);
        }
    }

    @Override // fse
    public final int c() {
        switch (this.a) {
        }
        return this.c.size();
    }

    @Override // fse
    public final int d() {
        switch (this.a) {
        }
        return this.b.size();
    }

    public /* synthetic */ ma() {
    }
}

// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ia extends nle {
    public final /* synthetic */ byte a = 0;
    public ArrayList b;
    public ArrayList c;

    public ia(ArrayList arrayList, ArrayList arrayList2) {
        this.b = arrayList;
        this.c = arrayList2;
    }

    @Override // nle
    public final boolean a(int i, int i2) {
        switch (this.a) {
            case 0:
                ja jaVar = (ja) this.b.get(i);
                ja jaVar2 = (ja) this.c.get(i2);
                if (jaVar.a != jaVar2.a) {
                    return false;
                }
                return jaVar.a(jaVar2);
            default:
                return true;
        }
    }

    @Override // nle
    public final boolean b(int i, int i2) {
        switch (this.a) {
            case 0:
                ja jaVar = (ja) this.b.get(i);
                ja jaVar2 = (ja) this.c.get(i2);
                if (jaVar.a == jaVar2.a) {
                    return jaVar.equals(jaVar2);
                }
                return false;
            default:
                b3c b3cVar = (b3c) this.b.get(i);
                b3c b3cVar2 = (b3c) this.c.get(i2);
                return b3cVar.a == b3cVar2.a && Objects.equals(b3cVar.b, b3cVar2.b);
        }
    }

    @Override // nle
    public final int c() {
        switch (this.a) {
        }
        return this.c.size();
    }

    @Override // nle
    public final int d() {
        switch (this.a) {
        }
        return this.b.size();
    }

    public /* synthetic */ ia() {
    }
}

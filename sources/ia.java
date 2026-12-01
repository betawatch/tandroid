// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ia extends soe {
    public final /* synthetic */ byte a = 0;
    public ArrayList b;
    public ArrayList c;

    public ia(ArrayList arrayList, ArrayList arrayList2) {
        this.b = arrayList;
        this.c = arrayList2;
    }

    @Override // soe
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

    @Override // soe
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
                n5c n5cVar = (n5c) this.b.get(i);
                n5c n5cVar2 = (n5c) this.c.get(i2);
                return n5cVar.a == n5cVar2.a && Objects.equals(n5cVar.b, n5cVar2.b);
        }
    }

    @Override // soe
    public final int c() {
        switch (this.a) {
        }
        return this.c.size();
    }

    @Override // soe
    public final int d() {
        switch (this.a) {
        }
        return this.b.size();
    }

    public /* synthetic */ ia() {
    }
}

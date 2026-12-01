// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ia extends toe {
    public final /* synthetic */ byte a = 0;
    public ArrayList b;
    public ArrayList c;

    public ia(ArrayList arrayList, ArrayList arrayList2) {
        this.b = arrayList;
        this.c = arrayList2;
    }

    @Override // toe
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

    @Override // toe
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
                p5c p5cVar = (p5c) this.b.get(i);
                p5c p5cVar2 = (p5c) this.c.get(i2);
                return p5cVar.a == p5cVar2.a && Objects.equals(p5cVar.b, p5cVar2.b);
        }
    }

    @Override // toe
    public final int c() {
        switch (this.a) {
        }
        return this.c.size();
    }

    @Override // toe
    public final int d() {
        switch (this.a) {
        }
        return this.b.size();
    }

    public /* synthetic */ ia() {
    }
}

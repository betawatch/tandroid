// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ja extends hre {
    public final /* synthetic */ byte a = 0;
    public ArrayList b;
    public ArrayList c;

    public ja(ArrayList arrayList, ArrayList arrayList2) {
        this.b = arrayList;
        this.c = arrayList2;
    }

    @Override // hre
    public final boolean a(int i, int i2) {
        switch (this.a) {
            case 0:
                ka kaVar = (ka) this.b.get(i);
                ka kaVar2 = (ka) this.c.get(i2);
                if (kaVar.a != kaVar2.a) {
                    return false;
                }
                return kaVar.a(kaVar2);
            default:
                return true;
        }
    }

    @Override // hre
    public final boolean b(int i, int i2) {
        switch (this.a) {
            case 0:
                ka kaVar = (ka) this.b.get(i);
                ka kaVar2 = (ka) this.c.get(i2);
                if (kaVar.a == kaVar2.a) {
                    return kaVar.equals(kaVar2);
                }
                return false;
            default:
                w7c w7cVar = (w7c) this.b.get(i);
                w7c w7cVar2 = (w7c) this.c.get(i2);
                return w7cVar.a == w7cVar2.a && Objects.equals(w7cVar.b, w7cVar2.b);
        }
    }

    @Override // hre
    public final int c() {
        switch (this.a) {
        }
        return this.c.size();
    }

    @Override // hre
    public final int d() {
        switch (this.a) {
        }
        return this.b.size();
    }

    public /* synthetic */ ja() {
    }
}

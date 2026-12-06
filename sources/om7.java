// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class om7 extends vy5 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public om7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override // vy5
    public final String toString() {
        return vy5.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final om7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            om7 om7Var = (om7) arrayList.get(i2);
            if (om7Var.b == i) {
                return om7Var;
            }
        }
        return null;
    }

    public final pm7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            pm7 pm7Var = (pm7) arrayList.get(i2);
            if (pm7Var.b == i) {
                return pm7Var;
            }
        }
        return null;
    }
}

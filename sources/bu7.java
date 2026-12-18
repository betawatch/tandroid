// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bu7 extends b66 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public bu7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override // b66
    public final String toString() {
        return b66.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final bu7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            bu7 bu7Var = (bu7) arrayList.get(i2);
            if (bu7Var.b == i) {
                return bu7Var;
            }
        }
        return null;
    }

    public final cu7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            cu7 cu7Var = (cu7) arrayList.get(i2);
            if (cu7Var.b == i) {
                return cu7Var;
            }
        }
        return null;
    }
}

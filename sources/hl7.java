// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hl7 extends lx5 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public hl7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override // lx5
    public final String toString() {
        return lx5.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final hl7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            hl7 hl7Var = (hl7) arrayList.get(i2);
            if (hl7Var.b == i) {
                return hl7Var;
            }
        }
        return null;
    }

    public final il7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            il7 il7Var = (il7) arrayList.get(i2);
            if (il7Var.b == i) {
                return il7Var;
            }
        }
        return null;
    }
}

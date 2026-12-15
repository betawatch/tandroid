// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ko7 extends y06 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public ko7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override // y06
    public final String toString() {
        return y06.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final ko7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ko7 ko7Var = (ko7) arrayList.get(i2);
            if (ko7Var.b == i) {
                return ko7Var;
            }
        }
        return null;
    }

    public final lo7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            lo7 lo7Var = (lo7) arrayList.get(i2);
            if (lo7Var.b == i) {
                return lo7Var;
            }
        }
        return null;
    }
}

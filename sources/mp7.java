// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class mp7 extends j16 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public mp7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override // j16
    public final String toString() {
        return j16.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final mp7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            mp7 mp7Var = (mp7) arrayList.get(i2);
            if (mp7Var.b == i) {
                return mp7Var;
            }
        }
        return null;
    }

    public final np7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            np7 np7Var = (np7) arrayList.get(i2);
            if (np7Var.b == i) {
                return np7Var;
            }
        }
        return null;
    }
}

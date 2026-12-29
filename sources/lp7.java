// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class lp7 extends k16 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public lp7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override // k16
    public final String toString() {
        return k16.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final lp7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            lp7 lp7Var = (lp7) arrayList.get(i2);
            if (lp7Var.b == i) {
                return lp7Var;
            }
        }
        return null;
    }

    public final mp7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            mp7 mp7Var = (mp7) arrayList.get(i2);
            if (mp7Var.b == i) {
                return mp7Var;
            }
        }
        return null;
    }
}

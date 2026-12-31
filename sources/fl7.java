// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fl7 extends zx5 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public fl7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override // zx5
    public final String toString() {
        return zx5.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final fl7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            fl7 fl7Var = (fl7) arrayList.get(i2);
            if (fl7Var.b == i) {
                return fl7Var;
            }
        }
        return null;
    }

    public final gl7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            gl7 gl7Var = (gl7) arrayList.get(i2);
            if (gl7Var.b == i) {
                return gl7Var;
            }
        }
        return null;
    }
}

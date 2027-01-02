// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qi7 extends xv5 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public qi7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override // xv5
    public final String toString() {
        return xv5.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final qi7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            qi7 qi7Var = (qi7) arrayList.get(i2);
            if (qi7Var.b == i) {
                return qi7Var;
            }
        }
        return null;
    }

    public final ri7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ri7 ri7Var = (ri7) arrayList.get(i2);
            if (ri7Var.b == i) {
                return ri7Var;
            }
        }
        return null;
    }
}

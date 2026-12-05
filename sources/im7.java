// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class im7 extends qy5 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public im7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override // qy5
    public final String toString() {
        return qy5.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final im7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            im7 im7Var = (im7) arrayList.get(i2);
            if (im7Var.b == i) {
                return im7Var;
            }
        }
        return null;
    }

    public final jm7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            jm7 jm7Var = (jm7) arrayList.get(i2);
            if (jm7Var.b == i) {
                return jm7Var;
            }
        }
        return null;
    }
}

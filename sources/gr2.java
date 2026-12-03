// default package

import java.util.Comparator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class gr2 {
    public static final er2 a = new er2();
    public static final fr2 b = new fr2(-1);
    public static final fr2 c = new fr2(1);

    public gr2 a(int i, int i2) {
        return er2.f(Integer.compare(i, i2));
    }

    public gr2 b(Object obj, Object obj2, Comparator comparator) {
        return er2.f(comparator.compare(obj, obj2));
    }

    public gr2 c(boolean z, boolean z2) {
        return er2.f(Boolean.compare(z, z2));
    }

    public gr2 d(boolean z, boolean z2) {
        return er2.f(Boolean.compare(z2, z));
    }

    public int e() {
        return 0;
    }
}

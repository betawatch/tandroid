// default package

import java.util.Comparator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class fr2 {
    public static final dr2 a = new dr2();
    public static final er2 b = new er2(-1);
    public static final er2 c = new er2(1);

    public fr2 a(int i, int i2) {
        return dr2.f(Integer.compare(i, i2));
    }

    public fr2 b(Object obj, Object obj2, Comparator comparator) {
        return dr2.f(comparator.compare(obj, obj2));
    }

    public fr2 c(boolean z, boolean z2) {
        return dr2.f(Boolean.compare(z, z2));
    }

    public fr2 d(boolean z, boolean z2) {
        return dr2.f(Boolean.compare(z2, z));
    }

    public int e() {
        return 0;
    }
}

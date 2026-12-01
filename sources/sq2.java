// default package

import java.util.Comparator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class sq2 {
    public static final qq2 a = new qq2();
    public static final rq2 b = new rq2(-1);
    public static final rq2 c = new rq2(1);

    public sq2 a(int i, int i2) {
        return qq2.f(Integer.compare(i, i2));
    }

    public sq2 b(Object obj, Object obj2, Comparator comparator) {
        return qq2.f(comparator.compare(obj, obj2));
    }

    public sq2 c(boolean z, boolean z2) {
        return qq2.f(Boolean.compare(z, z2));
    }

    public sq2 d(boolean z, boolean z2) {
        return qq2.f(Boolean.compare(z2, z));
    }

    public int e() {
        return 0;
    }
}

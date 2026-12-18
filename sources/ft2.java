// default package

import java.util.Comparator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class ft2 {
    public static final dt2 a = new dt2();
    public static final et2 b = new et2(-1);
    public static final et2 c = new et2(1);

    public ft2 a(int i, int i2) {
        return dt2.g(Integer.compare(i, i2));
    }

    public ft2 b(long j, long j2) {
        return dt2.g(Long.compare(j, j2));
    }

    public ft2 c(Object obj, Object obj2, Comparator comparator) {
        return dt2.g(comparator.compare(obj, obj2));
    }

    public ft2 d(boolean z, boolean z2) {
        return dt2.g(Boolean.compare(z, z2));
    }

    public ft2 e(boolean z, boolean z2) {
        return dt2.g(Boolean.compare(z2, z));
    }

    public int f() {
        return 0;
    }
}

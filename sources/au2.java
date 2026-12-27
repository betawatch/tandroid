// default package

import java.util.Comparator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class au2 {
    public static final yt2 a = new yt2();
    public static final zt2 b = new zt2(-1);
    public static final zt2 c = new zt2(1);

    public au2 a(int i, int i2) {
        return yt2.g(Integer.compare(i, i2));
    }

    public au2 b(long j, long j2) {
        return yt2.g(Long.compare(j, j2));
    }

    public au2 c(Object obj, Object obj2, Comparator comparator) {
        return yt2.g(comparator.compare(obj, obj2));
    }

    public au2 d(boolean z, boolean z2) {
        return yt2.g(Boolean.compare(z, z2));
    }

    public au2 e(boolean z, boolean z2) {
        return yt2.g(Boolean.compare(z2, z));
    }

    public int f() {
        return 0;
    }
}

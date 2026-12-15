// default package

import java.util.Comparator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class as2 {
    public static final yr2 a = new yr2();
    public static final zr2 b = new zr2(-1);
    public static final zr2 c = new zr2(1);

    public as2 a(int i, int i2) {
        return yr2.f(Integer.compare(i, i2));
    }

    public as2 b(Object obj, Object obj2, Comparator comparator) {
        return yr2.f(comparator.compare(obj, obj2));
    }

    public as2 c(boolean z, boolean z2) {
        return yr2.f(Boolean.compare(z, z2));
    }

    public as2 d(boolean z, boolean z2) {
        return yr2.f(Boolean.compare(z2, z));
    }

    public int e() {
        return 0;
    }
}

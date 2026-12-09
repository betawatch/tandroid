// default package

import java.util.Comparator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class pr2 {
    public static final nr2 a = new nr2();
    public static final or2 b = new or2(-1);
    public static final or2 c = new or2(1);

    public pr2 a(int i, int i2) {
        return nr2.f(Integer.compare(i, i2));
    }

    public pr2 b(Object obj, Object obj2, Comparator comparator) {
        return nr2.f(comparator.compare(obj, obj2));
    }

    public pr2 c(boolean z, boolean z2) {
        return nr2.f(Boolean.compare(z, z2));
    }

    public pr2 d(boolean z, boolean z2) {
        return nr2.f(Boolean.compare(z2, z));
    }

    public int e() {
        return 0;
    }
}

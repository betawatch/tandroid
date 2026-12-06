// default package

import java.util.Comparator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class kr2 {
    public static final ir2 a = new ir2();
    public static final jr2 b = new jr2(-1);
    public static final jr2 c = new jr2(1);

    public kr2 a(int i, int i2) {
        return ir2.f(Integer.compare(i, i2));
    }

    public kr2 b(Object obj, Object obj2, Comparator comparator) {
        return ir2.f(comparator.compare(obj, obj2));
    }

    public kr2 c(boolean z, boolean z2) {
        return ir2.f(Boolean.compare(z, z2));
    }

    public kr2 d(boolean z, boolean z2) {
        return ir2.f(Boolean.compare(z2, z));
    }

    public int e() {
        return 0;
    }
}

// default package

import java.util.Comparator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class or2 {
    public static final mr2 a = new mr2();
    public static final nr2 b = new nr2(-1);
    public static final nr2 c = new nr2(1);

    public or2 a(int i, int i2) {
        return mr2.f(Integer.compare(i, i2));
    }

    public or2 b(Object obj, Object obj2, Comparator comparator) {
        return mr2.f(comparator.compare(obj, obj2));
    }

    public or2 c(boolean z, boolean z2) {
        return mr2.f(Boolean.compare(z, z2));
    }

    public or2 d(boolean z, boolean z2) {
        return mr2.f(Boolean.compare(z2, z));
    }

    public int e() {
        return 0;
    }
}

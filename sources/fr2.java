// default package

import java.util.Comparator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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

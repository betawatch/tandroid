// default package

import java.util.Comparator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ap2 {
    public static final yo2 a = new yo2();
    public static final zo2 b = new zo2(-1);
    public static final zo2 c = new zo2(1);

    public ap2 a(int i, int i2) {
        return yo2.g(Integer.compare(i, i2));
    }

    public ap2 b(long j, long j2) {
        return yo2.g(Long.compare(j, j2));
    }

    public ap2 c(Object obj, Object obj2, Comparator comparator) {
        return yo2.g(comparator.compare(obj, obj2));
    }

    public ap2 d(boolean z, boolean z2) {
        return yo2.g(Boolean.compare(z, z2));
    }

    public ap2 e(boolean z, boolean z2) {
        return yo2.g(Boolean.compare(z2, z));
    }

    public int f() {
        return 0;
    }
}

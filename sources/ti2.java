// default package

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ti2 implements ri2, iz5, gz5 {
    public static final Map b;
    public final Class a;

    static {
        int i = 0;
        List b2 = dm2.b(us4.class, ws4.class, kt4.class, mt4.class, nt4.class, ot4.class, pt4.class, qt4.class, rt4.class, st4.class, vs4.class, xs4.class, ys4.class, zs4.class, at4.class, bt4.class, ct4.class, dt4.class, et4.class, ft4.class, ht4.class, it4.class, jt4.class);
        ArrayList arrayList = new ArrayList(em2.c(b2, 10));
        for (Object obj : b2) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new v08((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = dn6.e(arrayList);
    }

    public ti2(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override // ri2
    public final Class a() {
        return this.a;
    }

    public final String b() {
        String b2;
        Class cls = this.a;
        cls.getClass();
        String str = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String b3 = p0e.b(cls.getName());
                return b3 == null ? cls.getSimpleName() : b3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (b2 = p0e.b(componentType.getName())) != null) {
                str = b2.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return bhb.j(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int g = bhb.g(simpleName, '$', 0, 6);
            return g == -1 ? simpleName : simpleName.substring(g + 1, simpleName.length());
        }
        return bhb.j(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ti2) && hve.a(this).equals(hve.a((ti2) obj));
    }

    public final int hashCode() {
        return hve.a(this).hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}

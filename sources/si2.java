// default package

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class si2 implements qi2, fy5, dy5 {
    public static final Map b;
    public final Class a;

    static {
        int i = 0;
        List b2 = cm2.b(ps4.class, rs4.class, ft4.class, ht4.class, it4.class, jt4.class, kt4.class, lt4.class, mt4.class, nt4.class, qs4.class, ss4.class, ts4.class, us4.class, vs4.class, ws4.class, xs4.class, ys4.class, zs4.class, at4.class, ct4.class, dt4.class, et4.class);
        ArrayList arrayList = new ArrayList(dm2.c(b2, 10));
        for (Object obj : b2) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new oz7((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = zl6.e(arrayList);
    }

    public si2(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override // qi2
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
                String b3 = qyd.b(cls.getName());
                return b3 == null ? cls.getSimpleName() : b3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (b2 = qyd.b(componentType.getName())) != null) {
                str = b2.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return ufb.j(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int g = ufb.g(simpleName, '$', 0, 6);
            return g == -1 ? simpleName : simpleName.substring(g + 1, simpleName.length());
        }
        return ufb.j(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof si2) && fte.a(this).equals(fte.a((si2) obj));
    }

    public final int hashCode() {
        return fte.a(this).hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}

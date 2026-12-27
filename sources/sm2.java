// default package

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sm2 implements qm2, x96, v96 {
    public static final Map b;
    public final Class a;

    static {
        int i = 0;
        List b2 = cq2.b(u05.class, w05.class, k15.class, m15.class, n15.class, o15.class, p15.class, q15.class, r15.class, s15.class, v05.class, x05.class, y05.class, z05.class, a15.class, b15.class, c15.class, d15.class, e15.class, f15.class, h15.class, i15.class, j15.class);
        ArrayList arrayList = new ArrayList(dq2.c(b2, 10));
        for (Object obj : b2) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new ge8((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = ny6.e(arrayList);
    }

    public sm2(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override // qm2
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
                String b3 = e4g.b(cls.getName());
                return b3 == null ? cls.getSimpleName() : b3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (b2 = e4g.b(componentType.getName())) != null) {
                str = b2.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return wwb.j(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int g = wwb.g(simpleName, '$', 0, 6);
            return g == -1 ? simpleName : simpleName.substring(g + 1, simpleName.length());
        }
        return wwb.j(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof sm2) && fzg.a(this).equals(fzg.a((sm2) obj));
    }

    public final int hashCode() {
        return fzg.a(this).hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}

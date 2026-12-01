// default package

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class mj2 implements kj2, f06, d06 {
    public static final Map b;
    public final Class a;

    static {
        int i = 0;
        List b2 = wm2.b(qt4.class, st4.class, gu4.class, iu4.class, ju4.class, ku4.class, lu4.class, mu4.class, nu4.class, ou4.class, rt4.class, tt4.class, ut4.class, vt4.class, wt4.class, xt4.class, yt4.class, zt4.class, au4.class, bu4.class, du4.class, eu4.class, fu4.class);
        ArrayList arrayList = new ArrayList(xm2.c(b2, 10));
        for (Object obj : b2) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new a28((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = ao6.e(arrayList);
    }

    public mj2(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override // kj2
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
                String b3 = t1e.b(cls.getName());
                return b3 == null ? cls.getSimpleName() : b3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (b2 = t1e.b(componentType.getName())) != null) {
                str = b2.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return hib.j(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int g = hib.g(simpleName, '$', 0, 6);
            return g == -1 ? simpleName : simpleName.substring(g + 1, simpleName.length());
        }
        return hib.j(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof mj2) && mwe.a(this).equals(mwe.a((mj2) obj));
    }

    public final int hashCode() {
        return mwe.a(this).hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}

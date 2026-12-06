// default package

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ek2 implements ck2, p16, n16 {
    public static final Map b;
    public final Class a;

    static {
        int i = 0;
        List b2 = on2.b(yu4.class, av4.class, ov4.class, qv4.class, rv4.class, sv4.class, tv4.class, uv4.class, vv4.class, wv4.class, zu4.class, bv4.class, cv4.class, dv4.class, ev4.class, fv4.class, gv4.class, hv4.class, iv4.class, jv4.class, lv4.class, mv4.class, nv4.class);
        ArrayList arrayList = new ArrayList(pn2.c(b2, 10));
        for (Object obj : b2) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new e48((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = lp6.e(arrayList);
    }

    public ek2(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override // ck2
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
                String b3 = n4e.b(cls.getName());
                return b3 == null ? cls.getSimpleName() : b3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (b2 = n4e.b(componentType.getName())) != null) {
                str = b2.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return vkb.j(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int g = vkb.g(simpleName, '$', 0, 6);
            return g == -1 ? simpleName : simpleName.substring(g + 1, simpleName.length());
        }
        return vkb.j(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ek2) && eze.a(this).equals(eze.a((ek2) obj));
    }

    public final int hashCode() {
        return eze.a(this).hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}

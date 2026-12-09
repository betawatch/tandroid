// default package

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ik2 implements gk2, u26, s26 {
    public static final Map b;
    public final Class a;

    static {
        int i = 0;
        List b2 = tn2.b(dv4.class, fv4.class, tv4.class, vv4.class, wv4.class, xv4.class, yv4.class, zv4.class, aw4.class, bw4.class, ev4.class, gv4.class, hv4.class, iv4.class, jv4.class, kv4.class, lv4.class, mv4.class, nv4.class, ov4.class, qv4.class, rv4.class, sv4.class);
        ArrayList arrayList = new ArrayList(un2.c(b2, 10));
        for (Object obj : b2) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new m58((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = sq6.e(arrayList);
    }

    public ik2(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override // gk2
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
                String b3 = g5e.b(cls.getName());
                return b3 == null ? cls.getSimpleName() : b3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (b2 = g5e.b(componentType.getName())) != null) {
                str = b2.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return rlb.j(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int g = rlb.g(simpleName, '$', 0, 6);
            return g == -1 ? simpleName : simpleName.substring(g + 1, simpleName.length());
        }
        return rlb.j(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ik2) && c0f.a(this).equals(c0f.a((ik2) obj));
    }

    public final int hashCode() {
        return c0f.a(this).hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}

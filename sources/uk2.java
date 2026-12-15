// default package

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class uk2 implements sk2, q36, o36 {
    public static final Map b;
    public final Class a;

    static {
        int i = 0;
        List b2 = fo2.b(qv4.class, sv4.class, gw4.class, iw4.class, jw4.class, kw4.class, lw4.class, mw4.class, nw4.class, ow4.class, rv4.class, tv4.class, uv4.class, vv4.class, wv4.class, xv4.class, yv4.class, zv4.class, aw4.class, bw4.class, dw4.class, ew4.class, fw4.class);
        ArrayList arrayList = new ArrayList(go2.c(b2, 10));
        for (Object obj : b2) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new f68((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = nr6.e(arrayList);
    }

    public uk2(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override // sk2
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
                String b3 = h7e.b(cls.getName());
                return b3 == null ? cls.getSimpleName() : b3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (b2 = h7e.b(componentType.getName())) != null) {
                str = b2.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return fnb.j(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int g = fnb.g(simpleName, '$', 0, 6);
            return g == -1 ? simpleName : simpleName.substring(g + 1, simpleName.length());
        }
        return fnb.j(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof uk2) && z1f.a(this).equals(z1f.a((uk2) obj));
    }

    public final int hashCode() {
        return z1f.a(this).hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}

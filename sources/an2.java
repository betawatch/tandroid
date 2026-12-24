// default package

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class an2 implements ym2, fa6, da6 {
    public static final Map b;
    public final Class a;

    static {
        int i = 0;
        List b2 = kq2.b(a15.class, c15.class, q15.class, s15.class, t15.class, u15.class, v15.class, w15.class, x15.class, y15.class, b15.class, d15.class, e15.class, f15.class, g15.class, h15.class, i15.class, j15.class, k15.class, l15.class, n15.class, o15.class, p15.class);
        ArrayList arrayList = new ArrayList(lq2.c(b2, 10));
        for (Object obj : b2) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new le8((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = uy6.e(arrayList);
    }

    public an2(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override // ym2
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
                String b3 = uke.b(cls.getName());
                return b3 == null ? cls.getSimpleName() : b3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (b2 = uke.b(componentType.getName())) != null) {
                str = b2.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return dxb.j(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int g = dxb.g(simpleName, '$', 0, 6);
            return g == -1 ? simpleName : simpleName.substring(g + 1, simpleName.length());
        }
        return dxb.j(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof an2) && yff.a(this).equals(yff.a((an2) obj));
    }

    public final int hashCode() {
        return yff.a(this).hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}

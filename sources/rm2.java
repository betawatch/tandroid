// default package

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rm2 implements pm2, v96, t96 {
    public static final Map b;
    public final Class a;

    static {
        int i = 0;
        List b2 = bq2.b(t05.class, v05.class, j15.class, l15.class, m15.class, n15.class, o15.class, p15.class, q15.class, r15.class, u05.class, w05.class, x05.class, y05.class, z05.class, a15.class, b15.class, c15.class, d15.class, e15.class, g15.class, h15.class, i15.class);
        ArrayList arrayList = new ArrayList(cq2.d(b2, 10));
        for (Object obj : b2) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new gd8((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = zx6.e(arrayList);
    }

    public rm2(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override // pm2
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
                String b3 = h3g.b(cls.getName());
                return b3 == null ? cls.getSimpleName() : b3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (b2 = h3g.b(componentType.getName())) != null) {
                str = b2.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return yvb.j(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int g = yvb.g(simpleName, '$', 0, 6);
            return g == -1 ? simpleName : simpleName.substring(g + 1, simpleName.length());
        }
        return yvb.j(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof rm2) && txg.a(this).equals(txg.a((rm2) obj));
    }

    public final int hashCode() {
        return txg.a(this).hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}

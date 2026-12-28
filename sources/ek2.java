// default package

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ek2 implements ck2, a46, y36 {
    public static final Map b;
    public final Class a;

    static {
        int i = 0;
        List b2 = nn2.b(uw4.class, ww4.class, kx4.class, mx4.class, nx4.class, ox4.class, px4.class, qx4.class, rx4.class, sx4.class, vw4.class, xw4.class, yw4.class, zw4.class, ax4.class, bx4.class, cx4.class, dx4.class, ex4.class, fx4.class, hx4.class, ix4.class, jx4.class);
        ArrayList arrayList = new ArrayList(on2.c(b2, 10));
        for (Object obj : b2) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new m68((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = pr6.e(arrayList);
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
                String b3 = owg.b(cls.getName());
                return b3 == null ? cls.getSimpleName() : b3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (b2 = owg.b(componentType.getName())) != null) {
                str = b2.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return ilb.j(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int g = ilb.g(simpleName, '$', 0, 6);
            return g == -1 ? simpleName : simpleName.substring(g + 1, simpleName.length());
        }
        return ilb.j(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ek2) && yph.a(this).equals(yph.a((ek2) obj));
    }

    public final int hashCode() {
        return yph.a(this).hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}

// default package

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ti2 implements ri2, q06, o06 {
    public static final Map b;
    public final Class a;

    static {
        int i = 0;
        List b2 = am2.b(fu4.class, hu4.class, vu4.class, xu4.class, yu4.class, zu4.class, av4.class, bv4.class, cv4.class, dv4.class, gu4.class, iu4.class, ju4.class, ku4.class, lu4.class, mu4.class, nu4.class, ou4.class, pu4.class, qu4.class, su4.class, tu4.class, uu4.class);
        ArrayList arrayList = new ArrayList(bm2.c(b2, 10));
        for (Object obj : b2) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new u38((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = bp6.e(arrayList);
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
                String b3 = rmh.b(cls.getName());
                return b3 == null ? cls.getSimpleName() : b3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (b2 = rmh.b(componentType.getName())) != null) {
                str = b2.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return zfb.j(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int g = zfb.g(simpleName, '$', 0, 6);
            return g == -1 ? simpleName : simpleName.substring(g + 1, simpleName.length());
        }
        return zfb.j(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ti2) && w1i.a(this).equals(w1i.a((ti2) obj));
    }

    public final int hashCode() {
        return w1i.a(this).hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}

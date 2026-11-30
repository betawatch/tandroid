// default package

import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gr4 {
    public static final npa b = new npa(0);
    public final /* synthetic */ mr4 a;

    public gr4(mr4 mr4Var) {
        this.a = mr4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        npa npaVar = b;
        npa npaVar2 = (npa) npaVar.get(classLoader);
        if (npaVar2 == null) {
            npaVar2 = new npa(0);
            npaVar.put(classLoader, npaVar2);
        }
        Class cls = (Class) npaVar2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        npaVar2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new jq2(uv6.o("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new jq2(uv6.o("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final jq4 a(String str) {
        try {
            return (jq4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new jq2(uv6.o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new jq2(uv6.o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new jq2(uv6.o("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new jq2(uv6.o("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}

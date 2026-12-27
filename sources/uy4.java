// default package

import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uy4 {
    public static final y3b b = new y3b(0);
    public final /* synthetic */ az4 a;

    public uy4(az4 az4Var) {
        this.a = az4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        y3b y3bVar = b;
        y3b y3bVar2 = (y3b) y3bVar.get(classLoader);
        if (y3bVar2 == null) {
            y3bVar2 = new y3b(0);
            y3bVar.put(classLoader, y3bVar2);
        }
        Class cls = (Class) y3bVar2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        y3bVar2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new ju2(cz6.n("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new ju2(cz6.n("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final xx4 a(String str) {
        try {
            return (xx4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new ju2(cz6.n("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new ju2(cz6.n("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new ju2(cz6.n("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new ju2(cz6.n("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}

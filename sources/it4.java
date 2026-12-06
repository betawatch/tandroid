// default package

import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class it4 {
    public static final kta b = new kta(0);
    public final /* synthetic */ pt4 a;

    public it4(pt4 pt4Var) {
        this.a = pt4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        kta ktaVar = b;
        kta ktaVar2 = (kta) ktaVar.get(classLoader);
        if (ktaVar2 == null) {
            ktaVar2 = new kta(0);
            ktaVar.put(classLoader, ktaVar2);
        }
        Class cls = (Class) ktaVar2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        ktaVar2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new ur2(xg4.y("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new ur2(xg4.y("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final ks4 a(String str) {
        try {
            return (ks4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new ur2(xg4.y("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new ur2(xg4.y("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new ur2(xg4.y("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new ur2(xg4.y("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}

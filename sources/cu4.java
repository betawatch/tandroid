// default package

import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class cu4 {
    public static final mva b = new mva(0);
    public final /* synthetic */ iu4 a;

    public cu4(iu4 iu4Var) {
        this.a = iu4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        mva mvaVar = b;
        mva mvaVar2 = (mva) mvaVar.get(classLoader);
        if (mvaVar2 == null) {
            mvaVar2 = new mva(0);
            mvaVar.put(classLoader, mvaVar2);
        }
        Class cls = (Class) mvaVar2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        mvaVar2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new ks2(jo4.x("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new ks2(jo4.x("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final et4 a(String str) {
        try {
            return (et4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new ks2(jo4.x("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new ks2(jo4.x("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new ks2(jo4.x("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new ks2(jo4.x("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}

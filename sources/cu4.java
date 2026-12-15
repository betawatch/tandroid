// default package

import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cu4 {
    public static final ova b = new ova(0);
    public final /* synthetic */ iu4 a;

    public cu4(iu4 iu4Var) {
        this.a = iu4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        ova ovaVar = b;
        ova ovaVar2 = (ova) ovaVar.get(classLoader);
        if (ovaVar2 == null) {
            ovaVar2 = new ova(0);
            ovaVar.put(classLoader, ovaVar2);
        }
        Class cls = (Class) ovaVar2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        ovaVar2.put(str, cls2);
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

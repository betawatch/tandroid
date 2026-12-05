// default package

import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ft4 {
    public static final xsa b = new xsa(0);
    public final /* synthetic */ lt4 a;

    public ft4(lt4 lt4Var) {
        this.a = lt4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        xsa xsaVar = b;
        xsa xsaVar2 = (xsa) xsaVar.get(classLoader);
        if (xsaVar2 == null) {
            xsaVar2 = new xsa(0);
            xsaVar.put(classLoader, xsaVar2);
        }
        Class cls = (Class) xsaVar2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        xsaVar2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new qr2(wx6.o("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new qr2(wx6.o("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final is4 a(String str) {
        try {
            return (is4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new qr2(wx6.o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new qr2(wx6.o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new qr2(wx6.o("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new qr2(wx6.o("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}

// default package

import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class oq4 {
    public static final cka b = new cka(0);
    public final /* synthetic */ uq4 a;

    public oq4(uq4 uq4Var) {
        this.a = uq4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        cka ckaVar = b;
        cka ckaVar2 = (cka) ckaVar.get(classLoader);
        if (ckaVar2 == null) {
            ckaVar2 = new cka(0);
            ckaVar.put(classLoader, ckaVar2);
        }
        Class cls = (Class) ckaVar2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        ckaVar2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new kp2(tm6.p("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new kp2(tm6.p("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final sp4 a(String str) {
        try {
            return (sp4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new kp2(tm6.p("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new kp2(tm6.p("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new kp2(tm6.p("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new kp2(tm6.p("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}

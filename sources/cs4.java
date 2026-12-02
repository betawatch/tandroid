// default package

import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class cs4 {
    public static final vqa b = new vqa(0);
    public final /* synthetic */ is4 a;

    public cs4(is4 is4Var) {
        this.a = is4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        vqa vqaVar = b;
        vqa vqaVar2 = (vqa) vqaVar.get(classLoader);
        if (vqaVar2 == null) {
            vqaVar2 = new vqa(0);
            vqaVar.put(classLoader, vqaVar2);
        }
        Class cls = (Class) vqaVar2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        vqaVar2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new cr2(rw6.o("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new cr2(rw6.o("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final fr4 a(String str) {
        try {
            return (fr4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new cr2(rw6.o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new cr2(rw6.o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new cr2(rw6.o("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new cr2(rw6.o("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}

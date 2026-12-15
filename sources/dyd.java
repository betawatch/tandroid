// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class dyd extends qod {
    private static Map<Object, dyd> zzjr = new ConcurrentHashMap();
    protected kde zzjp;
    private int zzjq;

    public dyd() {
        this.zzex = 0;
        this.zzjp = kde.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, dyd dydVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(dydVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            gfc.h(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (e instanceof RuntimeException) {
                throw ((RuntimeException) e);
            }
            if (e instanceof Error) {
                throw ((Error) e);
            }
            str = "Unexpected exception thrown by generated accessor method.";
            gfc.h(str, e);
            return null;
        }
    }

    public static void c(Class cls, dyd dydVar) {
        zzjr.put(cls, dydVar);
    }

    public static dyd d(Class cls) {
        dyd dydVar = zzjr.get(cls);
        if (dydVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                dydVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                tu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (dydVar != null) {
            return dydVar;
        }
        String name = cls.getName();
        throw new IllegalStateException(name.length() != 0 ? "Unable to get default instance for: ".concat(name) : new String("Unable to get default instance for: "));
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((dyd) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        a9e a9eVar = a9e.c;
        a9eVar.getClass();
        return a9eVar.a(getClass()).f(this, (dyd) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        a9e a9eVar = a9e.c;
        a9eVar.getClass();
        int e = a9eVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        xtd.b(this, sb, 0);
        return sb.toString();
    }
}

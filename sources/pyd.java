// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class pyd extends cpd {
    private static Map<Object, pyd> zzjr = new ConcurrentHashMap();
    protected wde zzjp;
    private int zzjq;

    public pyd() {
        this.zzex = 0;
        this.zzjp = wde.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, pyd pydVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(pydVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            pfc.h(str, e);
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
            pfc.h(str, e);
            return null;
        }
    }

    public static void c(Class cls, pyd pydVar) {
        zzjr.put(cls, pydVar);
    }

    public static pyd d(Class cls) {
        pyd pydVar = zzjr.get(cls);
        if (pydVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                pydVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                wu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (pydVar != null) {
            return pydVar;
        }
        String name = cls.getName();
        throw new IllegalStateException(name.length() != 0 ? "Unable to get default instance for: ".concat(name) : new String("Unable to get default instance for: "));
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((pyd) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        m9e m9eVar = m9e.c;
        m9eVar.getClass();
        return m9eVar.a(getClass()).f(this, (pyd) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        m9e m9eVar = m9e.c;
        m9eVar.getClass();
        int e = m9eVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        jud.b(this, sb, 0);
        return sb.toString();
    }
}

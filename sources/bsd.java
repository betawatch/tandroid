// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class bsd extends oid {
    private static Map<Object, bsd> zzjr = new ConcurrentHashMap();
    protected j7e zzjp;
    private int zzjq;

    public bsd() {
        this.zzex = 0;
        this.zzjp = j7e.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, bsd bsdVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(bsdVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            fhc.g(str, e);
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
            fhc.g(str, e);
            return null;
        }
    }

    public static void c(Class cls, bsd bsdVar) {
        zzjr.put(cls, bsdVar);
    }

    public static bsd d(Class cls) {
        bsd bsdVar = zzjr.get(cls);
        if (bsdVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                bsdVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                js3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (bsdVar != null) {
            return bsdVar;
        }
        String name = cls.getName();
        throw new IllegalStateException(name.length() != 0 ? "Unable to get default instance for: ".concat(name) : new String("Unable to get default instance for: "));
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((bsd) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        z2e z2eVar = z2e.c;
        z2eVar.getClass();
        return z2eVar.a(getClass()).f(this, (bsd) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        z2e z2eVar = z2e.c;
        z2eVar.getClass();
        int e = z2eVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        vnd.b(this, sb, 0);
        return sb.toString();
    }
}

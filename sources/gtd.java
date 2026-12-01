// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class gtd extends sjd {
    private static Map<Object, gtd> zzjr = new ConcurrentHashMap();
    protected n8e zzjp;
    private int zzjq;

    public gtd() {
        this.zzex = 0;
        this.zzjp = n8e.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, gtd gtdVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(gtdVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            nic.g(str, e);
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
            nic.g(str, e);
            return null;
        }
    }

    public static void c(Class cls, gtd gtdVar) {
        zzjr.put(cls, gtdVar);
    }

    public static gtd d(Class cls) {
        gtd gtdVar = zzjr.get(cls);
        if (gtdVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                gtdVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                dt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (gtdVar != null) {
            return gtdVar;
        }
        String name = cls.getName();
        throw new IllegalStateException(name.length() != 0 ? "Unable to get default instance for: ".concat(name) : new String("Unable to get default instance for: "));
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((gtd) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        d4e d4eVar = d4e.c;
        d4eVar.getClass();
        return d4eVar.a(getClass()).f(this, (gtd) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        d4e d4eVar = d4e.c;
        d4eVar.getClass();
        int e = d4eVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        apd.b(this, sb, 0);
        return sb.toString();
    }
}

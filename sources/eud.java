// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class eud extends rkd {
    private static Map<Object, eud> zzjr = new ConcurrentHashMap();
    protected l9e zzjp;
    private int zzjq;

    public eud() {
        this.zzex = 0;
        this.zzjp = l9e.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, eud eudVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(eudVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            qkc.f(str, e);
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
            qkc.f(str, e);
            return null;
        }
    }

    public static void c(Class cls, eud eudVar) {
        zzjr.put(cls, eudVar);
    }

    public static eud d(Class cls) {
        eud eudVar = zzjr.get(cls);
        if (eudVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                eudVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                xt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (eudVar != null) {
            return eudVar;
        }
        String name = cls.getName();
        throw new IllegalStateException(name.length() != 0 ? "Unable to get default instance for: ".concat(name) : new String("Unable to get default instance for: "));
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((eud) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        b5e b5eVar = b5e.c;
        b5eVar.getClass();
        return b5eVar.a(getClass()).f(this, (eud) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        b5e b5eVar = b5e.c;
        b5eVar.getClass();
        int e = b5eVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        zpd.b(this, sb, 0);
        return sb.toString();
    }
}

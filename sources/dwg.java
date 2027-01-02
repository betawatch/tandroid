// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class dwg extends tmg {
    private static Map<Object, dwg> zzjr = new ConcurrentHashMap();
    protected ibh zzjp;
    private int zzjq;

    public dwg() {
        this.zzex = 0;
        this.zzjp = ibh.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, dwg dwgVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(dwgVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            o7f.g(str, e);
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
            o7f.g(str, e);
            return null;
        }
    }

    public static void c(Class cls, dwg dwgVar) {
        zzjr.put(cls, dwgVar);
    }

    public static dwg d(Class cls) {
        dwg dwgVar = zzjr.get(cls);
        if (dwgVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                dwgVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                cp3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (dwgVar != null) {
            return dwgVar;
        }
        String name = cls.getName();
        throw new IllegalStateException(name.length() != 0 ? "Unable to get default instance for: ".concat(name) : new String("Unable to get default instance for: "));
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((dwg) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        y6h y6hVar = y6h.c;
        y6hVar.getClass();
        return y6hVar.a(getClass()).f(this, (dwg) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        y6h y6hVar = y6h.c;
        y6hVar.getClass();
        int e = y6hVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        fsg.b(this, sb, 0);
        return sb.toString();
    }
}

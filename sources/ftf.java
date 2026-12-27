// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class ftf extends sjf {
    private static Map<Object, ftf> zzjr = new ConcurrentHashMap();
    protected l8g zzjp;
    private int zzjq;

    public ftf() {
        this.zzex = 0;
        this.zzjp = l8g.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, ftf ftfVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(ftfVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            mvd.h(str, e);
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
            mvd.h(str, e);
            return null;
        }
    }

    public static void c(Class cls, ftf ftfVar) {
        zzjr.put(cls, ftfVar);
    }

    public static ftf d(Class cls) {
        ftf ftfVar = zzjr.get(cls);
        if (ftfVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                ftfVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                av3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (ftfVar != null) {
            return ftfVar;
        }
        String name = cls.getName();
        throw new IllegalStateException(name.length() != 0 ? "Unable to get default instance for: ".concat(name) : new String("Unable to get default instance for: "));
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((ftf) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        b4g b4gVar = b4g.c;
        b4gVar.getClass();
        return b4gVar.a(getClass()).f(this, (ftf) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        b4g b4gVar = b4g.c;
        b4gVar.getClass();
        int e = b4gVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        gpf.b(this, sb, 0);
        return sb.toString();
    }
}

// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class cqf extends qof {
    private static final Map zzb = new ConcurrentHashMap();
    protected jsf zzc;
    private int zzd;

    public cqf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = jsf.e;
    }

    public static kqf b(kqf kqfVar) {
        int size = kqfVar.size();
        return kqfVar.zzg(size == 0 ? 10 : size << 1);
    }

    public static Object c(Method method, cqf cqfVar, Object... objArr) {
        try {
            return method.invoke(cqfVar, objArr);
        } catch (IllegalAccessException e) {
            qkc.f("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            qkc.f("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void e(Class cls, cqf cqfVar) {
        cqfVar.d();
        zzb.put(cls, cqfVar);
    }

    public static cqf k(Class cls) {
        Map map = zzb;
        cqf cqfVar = (cqf) map.get(cls);
        if (cqfVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                cqfVar = (cqf) map.get(cls);
            } catch (ClassNotFoundException e) {
                xt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (cqfVar != null) {
            return cqfVar;
        }
        try {
            cqf cqfVar2 = (cqf) ((cqf) nsf.a.allocateInstance(cls)).h(6, null);
            if (cqfVar2 != null) {
                map.put(cls, cqfVar2);
                return cqfVar2;
            }
            jnb.c();
            return null;
        } catch (InstantiationException e2) {
            bqa.k(e2);
            return null;
        }
    }

    @Override // qof
    public final int a(asf asfVar) {
        if (g()) {
            int d = asfVar.d(this);
            if (d >= 0) {
                return d;
            }
            jnb.g(cn9.k(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = asfVar.d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | d2;
            return d2;
        }
        jnb.g(cn9.k(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final void d() {
        this.zzd &= ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return xrf.c.a(getClass()).b(this, (cqf) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & TLObject.FLAG_31) | ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean g() {
        return (this.zzd & TLObject.FLAG_31) != 0;
    }

    public abstract Object h(int i, cqf cqfVar);

    public final int hashCode() {
        if (g()) {
            return xrf.c.a(getClass()).e(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int e = xrf.c.a(getClass()).e(this);
        this.zza = e;
        return e;
    }

    public final int i() {
        if (g()) {
            int d = xrf.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            jnb.g(cn9.k(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = xrf.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | d2;
            return d2;
        }
        jnb.g(cn9.k(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final bqf j() {
        return (bqf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = lrf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        lrf.c(this, sb, 0);
        return sb.toString();
    }
}

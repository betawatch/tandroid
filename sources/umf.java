// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class umf extends ilf {
    private static final Map zzb = new ConcurrentHashMap();
    protected bpf zzc;
    private int zzd;

    public umf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = bpf.e;
    }

    public static cnf b(cnf cnfVar) {
        int size = cnfVar.size();
        return cnfVar.zzg(size == 0 ? 10 : size << 1);
    }

    public static Object c(Method method, umf umfVar, Object... objArr) {
        try {
            return method.invoke(umfVar, objArr);
        } catch (IllegalAccessException e) {
            okb.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            okb.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void e(Class cls, umf umfVar) {
        umfVar.d();
        zzb.put(cls, umfVar);
    }

    public static umf k(Class cls) {
        Map map = zzb;
        umf umfVar = (umf) map.get(cls);
        if (umfVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                umfVar = (umf) map.get(cls);
            } catch (ClassNotFoundException e) {
                et3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (umfVar != null) {
            return umfVar;
        }
        try {
            umf umfVar2 = (umf) ((umf) fpf.a.allocateInstance(cls)).h(6, null);
            if (umfVar2 != null) {
                map.put(cls, umfVar2);
                return umfVar2;
            }
            okb.c();
            return null;
        } catch (InstantiationException e2) {
            ou9.i(e2);
            return null;
        }
    }

    @Override // ilf
    public final int a(sof sofVar) {
        if (g()) {
            int d = sofVar.d(this);
            if (d >= 0) {
                return d;
            }
            okb.g(mk9.k(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = sofVar.d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | d2;
            return d2;
        }
        okb.g(mk9.k(d2, "serialized size must be non-negative, was "));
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
        return pof.c.a(getClass()).b(this, (umf) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & TLObject.FLAG_31) | ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean g() {
        return (this.zzd & TLObject.FLAG_31) != 0;
    }

    public abstract Object h(int i, umf umfVar);

    public final int hashCode() {
        if (g()) {
            return pof.c.a(getClass()).f(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int f = pof.c.a(getClass()).f(this);
        this.zza = f;
        return f;
    }

    public final int i() {
        if (g()) {
            int d = pof.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            okb.g(mk9.k(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = pof.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | d2;
            return d2;
        }
        okb.g(mk9.k(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final tmf j() {
        return (tmf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = dof.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        dof.c(this, sb, 0);
        return sb.toString();
    }
}

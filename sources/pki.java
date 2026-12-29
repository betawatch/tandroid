// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class pki extends dji {
    private static final Map zzb = new ConcurrentHashMap();
    protected wmi zzc;
    private int zzd;

    public pki() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = wmi.e;
    }

    public static xki b(xki xkiVar) {
        int size = xkiVar.size();
        return xkiVar.zzg(size == 0 ? 10 : size << 1);
    }

    public static Object c(Method method, pki pkiVar, Object... objArr) {
        try {
            return method.invoke(pkiVar, objArr);
        } catch (IllegalAccessException e) {
            cze.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            cze.g("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void e(Class cls, pki pkiVar) {
        pkiVar.d();
        zzb.put(cls, pkiVar);
    }

    public static pki k(Class cls) {
        Map map = zzb;
        pki pkiVar = (pki) map.get(cls);
        if (pkiVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                pkiVar = (pki) map.get(cls);
            } catch (ClassNotFoundException e) {
                bs3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (pkiVar != null) {
            return pkiVar;
        }
        try {
            pki pkiVar2 = (pki) ((pki) ani.a.allocateInstance(cls)).h(6, null);
            if (pkiVar2 != null) {
                map.put(cls, pkiVar2);
                return pkiVar2;
            }
            rfe.a();
            return null;
        } catch (InstantiationException e2) {
            xha.p(e2);
            return null;
        }
    }

    @Override // dji
    public final int a(nmi nmiVar) {
        if (g()) {
            int e = nmiVar.e(this);
            if (e >= 0) {
                return e;
            }
            rfe.b(mob.j(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = nmiVar.e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        rfe.b(mob.j(e2, "serialized size must be non-negative, was "));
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
        return kmi.c.a(getClass()).b(this, (pki) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & TLObject.FLAG_31) | ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean g() {
        return (this.zzd & TLObject.FLAG_31) != 0;
    }

    public abstract Object h(int i, pki pkiVar);

    public final int hashCode() {
        if (g()) {
            return kmi.c.a(getClass()).f(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int f = kmi.c.a(getClass()).f(this);
        this.zza = f;
        return f;
    }

    public final int i() {
        if (g()) {
            int e = kmi.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            rfe.b(mob.j(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = kmi.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        rfe.b(mob.j(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final oki j() {
        return (oki) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = yli.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        yli.c(this, sb, 0);
        return sb.toString();
    }
}

// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class rrf extends fqf {
    private static final Map zzb = new ConcurrentHashMap();
    protected ytf zzc;
    private int zzd;

    public rrf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = ytf.e;
    }

    public static zrf b(zrf zrfVar) {
        int size = zrfVar.size();
        return zrfVar.zzg(size == 0 ? 10 : size << 1);
    }

    public static Object c(Method method, rrf rrfVar, Object... objArr) {
        try {
            return method.invoke(rrfVar, objArr);
        } catch (IllegalAccessException e) {
            ucc.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            ucc.g("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void e(Class cls, rrf rrfVar) {
        rrfVar.d();
        zzb.put(cls, rrfVar);
    }

    public static rrf k(Class cls) {
        Map map = zzb;
        rrf rrfVar = (rrf) map.get(cls);
        if (rrfVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                rrfVar = (rrf) map.get(cls);
            } catch (ClassNotFoundException e) {
                zt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (rrfVar != null) {
            return rrfVar;
        }
        try {
            rrf rrfVar2 = (rrf) ((rrf) cuf.a.allocateInstance(cls)).h(6, null);
            if (rrfVar2 != null) {
                map.put(cls, rrfVar2);
                return rrfVar2;
            }
            xob.b();
            return null;
        } catch (InstantiationException e2) {
            rla.l(e2);
            return null;
        }
    }

    @Override // fqf
    public final int a(ptf ptfVar) {
        if (g()) {
            int d = ptfVar.d(this);
            if (d >= 0) {
                return d;
            }
            xob.c(io9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = ptfVar.d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | d2;
            return d2;
        }
        xob.c(io9.j(d2, "serialized size must be non-negative, was "));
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
        return mtf.c.a(getClass()).b(this, (rrf) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & TLObject.FLAG_31) | ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean g() {
        return (this.zzd & TLObject.FLAG_31) != 0;
    }

    public abstract Object h(int i, rrf rrfVar);

    public final int hashCode() {
        if (g()) {
            return mtf.c.a(getClass()).e(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int e = mtf.c.a(getClass()).e(this);
        this.zza = e;
        return e;
    }

    public final int i() {
        if (g()) {
            int d = mtf.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            xob.c(io9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = mtf.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | d2;
            return d2;
        }
        xob.c(io9.j(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final qrf j() {
        return (qrf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = atf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        atf.c(this, sb, 0);
        return sb.toString();
    }
}

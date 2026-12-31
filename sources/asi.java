// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class asi extends oqi {
    private static final Map zzb = new ConcurrentHashMap();
    protected hui zzc;
    private int zzd;

    public asi() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = hui.e;
    }

    public static isi b(isi isiVar) {
        int size = isiVar.size();
        return isiVar.zzg(size == 0 ? 10 : size << 1);
    }

    public static Object c(Method method, asi asiVar, Object... objArr) {
        try {
            return method.invoke(asiVar, objArr);
        } catch (IllegalAccessException e) {
            v8f.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            v8f.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void e(Class cls, asi asiVar) {
        asiVar.d();
        zzb.put(cls, asiVar);
    }

    public static asi k(Class cls) {
        Map map = zzb;
        asi asiVar = (asi) map.get(cls);
        if (asiVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                asiVar = (asi) map.get(cls);
            } catch (ClassNotFoundException e) {
                lq3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (asiVar != null) {
            return asiVar;
        }
        try {
            asi asiVar2 = (asi) ((asi) lui.a.allocateInstance(cls)).h(6, null);
            if (asiVar2 != null) {
                map.put(cls, asiVar2);
                return asiVar2;
            }
            une.a();
            return null;
        } catch (InstantiationException e2) {
            qba.p(e2);
            return null;
        }
    }

    @Override // oqi
    public final int a(yti ytiVar) {
        if (g()) {
            int e = ytiVar.e(this);
            if (e >= 0) {
                return e;
            }
            une.b(loa.k(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = ytiVar.e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        une.b(loa.k(e2, "serialized size must be non-negative, was "));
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
        return vti.c.a(getClass()).b(this, (asi) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & TLObject.FLAG_31) | ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean g() {
        return (this.zzd & TLObject.FLAG_31) != 0;
    }

    public abstract Object h(int i, asi asiVar);

    public final int hashCode() {
        if (g()) {
            return vti.c.a(getClass()).f(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int f = vti.c.a(getClass()).f(this);
        this.zza = f;
        return f;
    }

    public final int i() {
        if (g()) {
            int e = vti.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            une.b(loa.k(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = vti.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        une.b(loa.k(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final zri j() {
        return (zri) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = jti.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        jti.c(this, sb, 0);
        return sb.toString();
    }
}

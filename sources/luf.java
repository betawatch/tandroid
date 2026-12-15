// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class luf extends zsf {
    private static final Map zzb = new ConcurrentHashMap();
    protected swf zzc;
    private int zzd;

    public luf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = swf.e;
    }

    public static tuf b(tuf tufVar) {
        int size = tufVar.size();
        return tufVar.zzg(size == 0 ? 10 : size << 1);
    }

    public static Object c(Method method, luf lufVar, Object... objArr) {
        try {
            return method.invoke(lufVar, objArr);
        } catch (IllegalAccessException e) {
            nfc.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            nfc.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void e(Class cls, luf lufVar) {
        lufVar.d();
        zzb.put(cls, lufVar);
    }

    public static luf k(Class cls) {
        Map map = zzb;
        luf lufVar = (luf) map.get(cls);
        if (lufVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                lufVar = (luf) map.get(cls);
            } catch (ClassNotFoundException e) {
                vu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (lufVar != null) {
            return lufVar;
        }
        try {
            luf lufVar2 = (luf) ((luf) wwf.a.allocateInstance(cls)).h(6, null);
            if (lufVar2 != null) {
                map.put(cls, lufVar2);
                return lufVar2;
            }
            prb.a();
            return null;
        } catch (InstantiationException e2) {
            jja.l(e2);
            return null;
        }
    }

    @Override // zsf
    public final int a(jwf jwfVar) {
        if (g()) {
            int d = jwfVar.d(this);
            if (d >= 0) {
                return d;
            }
            prb.b(ps9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = jwfVar.d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | d2;
            return d2;
        }
        prb.b(ps9.j(d2, "serialized size must be non-negative, was "));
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
        return gwf.c.a(getClass()).b(this, (luf) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & TLObject.FLAG_31) | ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean g() {
        return (this.zzd & TLObject.FLAG_31) != 0;
    }

    public abstract Object h(int i, luf lufVar);

    public final int hashCode() {
        if (g()) {
            return gwf.c.a(getClass()).e(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int e = gwf.c.a(getClass()).e(this);
        this.zza = e;
        return e;
    }

    public final int i() {
        if (g()) {
            int d = gwf.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            prb.b(ps9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = gwf.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | d2;
            return d2;
        }
        prb.b(ps9.j(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final kuf j() {
        return (kuf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = uvf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        uvf.c(this, sb, 0);
        return sb.toString();
    }
}

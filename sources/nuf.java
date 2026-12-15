// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class nuf extends btf {
    private static final Map zzb = new ConcurrentHashMap();
    protected uwf zzc;
    private int zzd;

    public nuf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = uwf.e;
    }

    public static vuf b(vuf vufVar) {
        int size = vufVar.size();
        return vufVar.zzg(size == 0 ? 10 : size << 1);
    }

    public static Object c(Method method, nuf nufVar, Object... objArr) {
        try {
            return method.invoke(nufVar, objArr);
        } catch (IllegalAccessException e) {
            pfc.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            pfc.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void e(Class cls, nuf nufVar) {
        nufVar.d();
        zzb.put(cls, nufVar);
    }

    public static nuf k(Class cls) {
        Map map = zzb;
        nuf nufVar = (nuf) map.get(cls);
        if (nufVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                nufVar = (nuf) map.get(cls);
            } catch (ClassNotFoundException e) {
                wu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (nufVar != null) {
            return nufVar;
        }
        try {
            nuf nufVar2 = (nuf) ((nuf) ywf.a.allocateInstance(cls)).h(6, null);
            if (nufVar2 != null) {
                map.put(cls, nufVar2);
                return nufVar2;
            }
            trb.a();
            return null;
        } catch (InstantiationException e2) {
            kja.l(e2);
            return null;
        }
    }

    @Override // btf
    public final int a(lwf lwfVar) {
        if (g()) {
            int d = lwfVar.d(this);
            if (d >= 0) {
                return d;
            }
            trb.b(qs9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = lwfVar.d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | d2;
            return d2;
        }
        trb.b(qs9.j(d2, "serialized size must be non-negative, was "));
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
        return iwf.c.a(getClass()).b(this, (nuf) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & TLObject.FLAG_31) | ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean g() {
        return (this.zzd & TLObject.FLAG_31) != 0;
    }

    public abstract Object h(int i, nuf nufVar);

    public final int hashCode() {
        if (g()) {
            return iwf.c.a(getClass()).e(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int e = iwf.c.a(getClass()).e(this);
        this.zza = e;
        return e;
    }

    public final int i() {
        if (g()) {
            int d = iwf.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            trb.b(qs9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = iwf.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | d2;
            return d2;
        }
        trb.b(qs9.j(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final muf j() {
        return (muf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = wvf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        wvf.c(this, sb, 0);
        return sb.toString();
    }
}

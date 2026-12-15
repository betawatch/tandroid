// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class buf extends psf {
    private static final Map zzb = new ConcurrentHashMap();
    protected iwf zzc;
    private int zzd;

    public buf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = iwf.e;
    }

    public static juf b(juf jufVar) {
        int size = jufVar.size();
        return jufVar.zzg(size == 0 ? 10 : size << 1);
    }

    public static Object c(Method method, buf bufVar, Object... objArr) {
        try {
            return method.invoke(bufVar, objArr);
        } catch (IllegalAccessException e) {
            gfc.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            gfc.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void e(Class cls, buf bufVar) {
        bufVar.d();
        zzb.put(cls, bufVar);
    }

    public static buf k(Class cls) {
        Map map = zzb;
        buf bufVar = (buf) map.get(cls);
        if (bufVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                bufVar = (buf) map.get(cls);
            } catch (ClassNotFoundException e) {
                tu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (bufVar != null) {
            return bufVar;
        }
        try {
            buf bufVar2 = (buf) ((buf) mwf.a.allocateInstance(cls)).h(6, null);
            if (bufVar2 != null) {
                map.put(cls, bufVar2);
                return bufVar2;
            }
            irb.a();
            return null;
        } catch (InstantiationException e2) {
            gja.l(e2);
            return null;
        }
    }

    @Override // psf
    public final int a(zvf zvfVar) {
        if (g()) {
            int d = zvfVar.d(this);
            if (d >= 0) {
                return d;
            }
            irb.b(ms9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = zvfVar.d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | d2;
            return d2;
        }
        irb.b(ms9.j(d2, "serialized size must be non-negative, was "));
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
        return wvf.c.a(getClass()).b(this, (buf) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & TLObject.FLAG_31) | ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean g() {
        return (this.zzd & TLObject.FLAG_31) != 0;
    }

    public abstract Object h(int i, buf bufVar);

    public final int hashCode() {
        if (g()) {
            return wvf.c.a(getClass()).e(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int e = wvf.c.a(getClass()).e(this);
        this.zza = e;
        return e;
    }

    public final int i() {
        if (g()) {
            int d = wvf.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            irb.b(ms9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = wvf.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | d2;
            return d2;
        }
        irb.b(ms9.j(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final auf j() {
        return (auf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = kvf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        kvf.c(this, sb, 0);
        return sb.toString();
    }
}

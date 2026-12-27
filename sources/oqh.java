// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class oqh extends bph {
    private static final Map zzb = new ConcurrentHashMap();
    protected vsh zzc;
    private int zzd;

    public oqh() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = vsh.e;
    }

    public static wqh b(wqh wqhVar) {
        int size = wqhVar.size();
        return wqhVar.zzg(size == 0 ? 10 : size << 1);
    }

    public static Object c(Method method, oqh oqhVar, Object... objArr) {
        try {
            return method.invoke(oqhVar, objArr);
        } catch (IllegalAccessException e) {
            zwd.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            zwd.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void e(Class cls, oqh oqhVar) {
        oqhVar.d();
        zzb.put(cls, oqhVar);
    }

    public static oqh k(Class cls) {
        Map map = zzb;
        oqh oqhVar = (oqh) map.get(cls);
        if (oqhVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                oqhVar = (oqh) map.get(cls);
            } catch (ClassNotFoundException e) {
                bv3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (oqhVar != null) {
            return oqhVar;
        }
        try {
            oqh oqhVar2 = (oqh) ((oqh) zsh.a.allocateInstance(cls)).h(6, null);
            if (oqhVar2 != null) {
                map.put(cls, oqhVar2);
                return oqhVar2;
            }
            dld.a();
            return null;
        } catch (InstantiationException e2) {
            oga.r(e2);
            return null;
        }
    }

    @Override // bph
    public final int a(msh mshVar) {
        if (g()) {
            int e = mshVar.e(this);
            if (e >= 0) {
                return e;
            }
            dld.b(ayb.i(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = mshVar.e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        dld.b(ayb.i(e2, "serialized size must be non-negative, was "));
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
        return jsh.c.a(getClass()).c(this, (oqh) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & TLObject.FLAG_31) | ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean g() {
        return (this.zzd & TLObject.FLAG_31) != 0;
    }

    public abstract Object h(int i, oqh oqhVar);

    public final int hashCode() {
        if (g()) {
            return jsh.c.a(getClass()).f(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int f = jsh.c.a(getClass()).f(this);
        this.zza = f;
        return f;
    }

    public final int i() {
        if (g()) {
            int e = jsh.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            dld.b(ayb.i(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = jsh.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        dld.b(ayb.i(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final nqh j() {
        return (nqh) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = xrh.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        xrh.c(this, sb, 0);
        return sb.toString();
    }
}

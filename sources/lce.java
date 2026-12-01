// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class lce extends a2e {
    private static final Map zzb = new ConcurrentHashMap();
    protected qoe zzc;
    private int zzd;

    public lce() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = qoe.f;
    }

    public static final boolean c(lce lceVar, boolean z) {
        byte byteValue = ((Byte) lceVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean e = rke.c.a(lceVar.getClass()).e(lceVar);
        if (z) {
            lceVar.d(2);
        }
        return e;
    }

    public static lce h(Class cls) {
        Map map = zzb;
        lce lceVar = (lce) map.get(cls);
        if (lceVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                lceVar = (lce) map.get(cls);
            } catch (ClassNotFoundException e) {
                et3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (lceVar != null) {
            return lceVar;
        }
        try {
            lce lceVar2 = (lce) ((lce) vpe.a.allocateInstance(cls)).d(6);
            if (lceVar2 != null) {
                map.put(cls, lceVar2);
                return lceVar2;
            }
            qmb.c();
            return null;
        } catch (InstantiationException e2) {
            vka.k(e2);
            return null;
        }
    }

    public static Object i(Method method, lce lceVar, Object... objArr) {
        try {
            return method.invoke(lceVar, objArr);
        } catch (IllegalAccessException e) {
            kic.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            kic.g("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void k(Class cls, lce lceVar) {
        lceVar.j();
        zzb.put(cls, lceVar);
    }

    @Override // a2e
    public final int b(jle jleVar) {
        if (m()) {
            int f = jleVar.f(this);
            if (f >= 0) {
                return f;
            }
            qmb.g(mm9.j(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = jleVar.f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | f2;
            return f2;
        }
        qmb.g(mm9.j(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int f = rke.c.a(getClass()).f(this);
            if (f >= 0) {
                return f;
            }
            qmb.g(mm9.j(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = rke.c.a(getClass()).f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | f2;
            return f2;
        }
        qmb.g(mm9.j(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return rke.c.a(getClass()).b(this, (lce) obj);
    }

    public final nae f() {
        return (nae) d(5);
    }

    public final nae g() {
        nae naeVar = (nae) d(5);
        if (!naeVar.a.equals(this)) {
            if (!naeVar.b.m()) {
                lce lceVar = (lce) naeVar.a.d(4);
                rke.c.a(lceVar.getClass()).zzg(lceVar, naeVar.b);
                naeVar.b = lceVar;
            }
            lce lceVar2 = naeVar.b;
            rke.c.a(lceVar2.getClass()).zzg(lceVar2, this);
        }
        return naeVar;
    }

    public final int hashCode() {
        if (m()) {
            return rke.c.a(getClass()).d(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int d = rke.c.a(getClass()).d(this);
        this.zza = d;
        return d;
    }

    public final void j() {
        this.zzd &= ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final void l() {
        this.zzd = (this.zzd & TLObject.FLAG_31) | ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean m() {
        return (this.zzd & TLObject.FLAG_31) != 0;
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = oje.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        oje.c(this, sb, 0);
        return sb.toString();
    }
}

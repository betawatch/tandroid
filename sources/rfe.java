// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class rfe extends h5e {
    private static final Map zzb = new ConcurrentHashMap();
    protected vre zzc;
    private int zzd;

    public rfe() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = vre.f;
    }

    public static final boolean c(rfe rfeVar, boolean z) {
        byte byteValue = ((Byte) rfeVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean e = wne.c.a(rfeVar.getClass()).e(rfeVar);
        if (z) {
            rfeVar.d(2);
        }
        return e;
    }

    public static rfe h(Class cls) {
        Map map = zzb;
        rfe rfeVar = (rfe) map.get(cls);
        if (rfeVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                rfeVar = (rfe) map.get(cls);
            } catch (ClassNotFoundException e) {
                fu3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (rfeVar != null) {
            return rfeVar;
        }
        try {
            rfe rfeVar2 = (rfe) ((rfe) ate.a.allocateInstance(cls)).d(6);
            if (rfeVar2 != null) {
                map.put(cls, rfeVar2);
                return rfeVar2;
            }
            xpb.b();
            return null;
        } catch (InstantiationException e2) {
            sma.l(e2);
            return null;
        }
    }

    public static Object i(Method method, rfe rfeVar, Object... objArr) {
        try {
            return method.invoke(rfeVar, objArr);
        } catch (IllegalAccessException e) {
            odc.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            odc.g("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void k(Class cls, rfe rfeVar) {
        rfeVar.j();
        zzb.put(cls, rfeVar);
    }

    @Override // h5e
    public final int b(ooe ooeVar) {
        if (m()) {
            int f = ooeVar.f(this);
            if (f >= 0) {
                return f;
            }
            xpb.d(gp9.k(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = ooeVar.f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | f2;
            return f2;
        }
        xpb.d(gp9.k(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int f = wne.c.a(getClass()).f(this);
            if (f >= 0) {
                return f;
            }
            xpb.d(gp9.k(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = wne.c.a(getClass()).f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | f2;
            return f2;
        }
        xpb.d(gp9.k(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return wne.c.a(getClass()).c(this, (rfe) obj);
    }

    public final tde f() {
        return (tde) d(5);
    }

    public final tde g() {
        tde tdeVar = (tde) d(5);
        if (!tdeVar.a.equals(this)) {
            if (!tdeVar.b.m()) {
                rfe rfeVar = (rfe) tdeVar.a.d(4);
                wne.c.a(rfeVar.getClass()).zzg(rfeVar, tdeVar.b);
                tdeVar.b = rfeVar;
            }
            rfe rfeVar2 = tdeVar.b;
            wne.c.a(rfeVar2.getClass()).zzg(rfeVar2, this);
        }
        return tdeVar;
    }

    public final int hashCode() {
        if (m()) {
            return wne.c.a(getClass()).d(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int d = wne.c.a(getClass()).d(this);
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
        char[] cArr = tme.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        tme.c(this, sb, 0);
        return sb.toString();
    }
}

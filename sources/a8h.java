// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class a8h extends qxg {
    private static final Map zzb = new ConcurrentHashMap();
    protected dkh zzc;
    private int zzd;

    public a8h() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = dkh.f;
    }

    public static final boolean c(a8h a8hVar, boolean z) {
        byte byteValue = ((Byte) a8hVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean e = egh.c.a(a8hVar.getClass()).e(a8hVar);
        if (z) {
            a8hVar.d(2);
        }
        return e;
    }

    public static a8h h(Class cls) {
        Map map = zzb;
        a8h a8hVar = (a8h) map.get(cls);
        if (a8hVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                a8hVar = (a8h) map.get(cls);
            } catch (ClassNotFoundException e) {
                bs3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (a8hVar != null) {
            return a8hVar;
        }
        try {
            a8h a8hVar2 = (a8h) ((a8h) ilh.a.allocateInstance(cls)).d(6);
            if (a8hVar2 != null) {
                map.put(cls, a8hVar2);
                return a8hVar2;
            }
            rfe.a();
            return null;
        } catch (InstantiationException e2) {
            xha.p(e2);
            return null;
        }
    }

    public static Object i(Method method, a8h a8hVar, Object... objArr) {
        try {
            return method.invoke(a8hVar, objArr);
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

    public static void k(Class cls, a8h a8hVar) {
        a8hVar.j();
        zzb.put(cls, a8hVar);
    }

    @Override // qxg
    public final int b(wgh wghVar) {
        if (m()) {
            int f = wghVar.f(this);
            if (f >= 0) {
                return f;
            }
            rfe.b(mob.j(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = wghVar.f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | f2;
            return f2;
        }
        rfe.b(mob.j(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int f = egh.c.a(getClass()).f(this);
            if (f >= 0) {
                return f;
            }
            rfe.b(mob.j(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = egh.c.a(getClass()).f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | f2;
            return f2;
        }
        rfe.b(mob.j(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return egh.c.a(getClass()).c(this, (a8h) obj);
    }

    public final c6h f() {
        return (c6h) d(5);
    }

    public final c6h g() {
        c6h c6hVar = (c6h) d(5);
        if (!c6hVar.a.equals(this)) {
            if (!c6hVar.b.m()) {
                a8h a8hVar = (a8h) c6hVar.a.d(4);
                egh.c.a(a8hVar.getClass()).zzg(a8hVar, c6hVar.b);
                c6hVar.b = a8hVar;
            }
            a8h a8hVar2 = c6hVar.b;
            egh.c.a(a8hVar2.getClass()).zzg(a8hVar2, this);
        }
        return c6hVar;
    }

    public final int hashCode() {
        if (m()) {
            return egh.c.a(getClass()).d(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int d = egh.c.a(getClass()).d(this);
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
        char[] cArr = cfh.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        cfh.c(this, sb, 0);
        return sb.toString();
    }
}

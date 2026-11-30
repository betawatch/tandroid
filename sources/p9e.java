// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class p9e extends ezd {
    private static final Map zzb = new ConcurrentHashMap();
    protected wle zzc;
    private int zzd;

    public p9e() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = wle.f;
    }

    public static final boolean c(p9e p9eVar, boolean z) {
        byte byteValue = ((Byte) p9eVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean d = whe.c.a(p9eVar.getClass()).d(p9eVar);
        if (z) {
            p9eVar.d(2);
        }
        return d;
    }

    public static p9e h(Class cls) {
        Map map = zzb;
        p9e p9eVar = (p9e) map.get(cls);
        if (p9eVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                p9eVar = (p9e) map.get(cls);
            } catch (ClassNotFoundException e) {
                bv3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (p9eVar != null) {
            return p9eVar;
        }
        try {
            p9e p9eVar2 = (p9e) ((p9e) bne.a.allocateInstance(cls)).d(6);
            if (p9eVar2 != null) {
                map.put(cls, p9eVar2);
                return p9eVar2;
            }
            wtb.g();
            return null;
        } catch (InstantiationException e2) {
            eu9.l(e2);
            return null;
        }
    }

    public static Object i(Method method, p9e p9eVar, Object... objArr) {
        try {
            return method.invoke(p9eVar, objArr);
        } catch (IllegalAccessException e) {
            wtb.j("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            wtb.j("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void k(Class cls, p9e p9eVar) {
        p9eVar.j();
        zzb.put(cls, p9eVar);
    }

    @Override // ezd
    public final int b(oie oieVar) {
        if (m()) {
            int e = oieVar.e(this);
            if (e >= 0) {
                return e;
            }
            wtb.i(ck9.k(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = oieVar.e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        wtb.i(ck9.k(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int e = whe.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            wtb.i(ck9.k(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = whe.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        wtb.i(ck9.k(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return whe.c.a(getClass()).b(this, (p9e) obj);
    }

    public final r7e f() {
        return (r7e) d(5);
    }

    public final r7e g() {
        r7e r7eVar = (r7e) d(5);
        if (!r7eVar.a.equals(this)) {
            if (!r7eVar.b.m()) {
                p9e p9eVar = (p9e) r7eVar.a.d(4);
                whe.c.a(p9eVar.getClass()).zzg(p9eVar, r7eVar.b);
                r7eVar.b = p9eVar;
            }
            p9e p9eVar2 = r7eVar.b;
            whe.c.a(p9eVar2.getClass()).zzg(p9eVar2, this);
        }
        return r7eVar;
    }

    public final int hashCode() {
        if (m()) {
            return whe.c.a(getClass()).c(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int c = whe.c.a(getClass()).c(this);
        this.zza = c;
        return c;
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
        char[] cArr = tge.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        tge.c(this, sb, 0);
        return sb.toString();
    }
}

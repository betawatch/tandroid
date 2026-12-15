// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class the extends j7e {
    private static final Map zzb = new ConcurrentHashMap();
    protected yte zzc;
    private int zzd;

    public the() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = yte.f;
    }

    public static final boolean c(the theVar, boolean z) {
        byte byteValue = ((Byte) theVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean d = zpe.c.a(theVar.getClass()).d(theVar);
        if (z) {
            theVar.d(2);
        }
        return d;
    }

    public static the h(Class cls) {
        Map map = zzb;
        the theVar = (the) map.get(cls);
        if (theVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                theVar = (the) map.get(cls);
            } catch (ClassNotFoundException e) {
                vu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (theVar != null) {
            return theVar;
        }
        try {
            the theVar2 = (the) ((the) dve.a.allocateInstance(cls)).d(6);
            if (theVar2 != null) {
                map.put(cls, theVar2);
                return theVar2;
            }
            prb.a();
            return null;
        } catch (InstantiationException e2) {
            jja.l(e2);
            return null;
        }
    }

    public static Object i(Method method, the theVar, Object... objArr) {
        try {
            return method.invoke(theVar, objArr);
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

    public static void k(Class cls, the theVar) {
        theVar.j();
        zzb.put(cls, theVar);
    }

    @Override // j7e
    public final int b(rqe rqeVar) {
        if (m()) {
            int e = rqeVar.e(this);
            if (e >= 0) {
                return e;
            }
            prb.b(ps9.j(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = rqeVar.e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        prb.b(ps9.j(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int e = zpe.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            prb.b(ps9.j(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = zpe.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        prb.b(ps9.j(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zpe.c.a(getClass()).b(this, (the) obj);
    }

    public final vfe f() {
        return (vfe) d(5);
    }

    public final vfe g() {
        vfe vfeVar = (vfe) d(5);
        if (!vfeVar.a.equals(this)) {
            if (!vfeVar.b.m()) {
                the theVar = (the) vfeVar.a.d(4);
                zpe.c.a(theVar.getClass()).zzg(theVar, vfeVar.b);
                vfeVar.b = theVar;
            }
            the theVar2 = vfeVar.b;
            zpe.c.a(theVar2.getClass()).zzg(theVar2, this);
        }
        return vfeVar;
    }

    public final int hashCode() {
        if (m()) {
            return zpe.c.a(getClass()).c(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int c = zpe.c.a(getClass()).c(this);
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
        char[] cArr = woe.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        woe.c(this, sb, 0);
        return sb.toString();
    }
}

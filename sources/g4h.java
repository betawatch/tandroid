// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class g4h extends vtg {
    private static final Map zzb = new ConcurrentHashMap();
    protected jgh zzc;
    private int zzd;

    public g4h() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = jgh.f;
    }

    public static final boolean c(g4h g4hVar, boolean z) {
        byte byteValue = ((Byte) g4hVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean e = kch.c.a(g4hVar.getClass()).e(g4hVar);
        if (z) {
            g4hVar.d(2);
        }
        return e;
    }

    public static g4h h(Class cls) {
        Map map = zzb;
        g4h g4hVar = (g4h) map.get(cls);
        if (g4hVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                g4hVar = (g4h) map.get(cls);
            } catch (ClassNotFoundException e) {
                as3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (g4hVar != null) {
            return g4hVar;
        }
        try {
            g4h g4hVar2 = (g4h) ((g4h) ohh.a.allocateInstance(cls)).d(6);
            if (g4hVar2 != null) {
                map.put(cls, g4hVar2);
                return g4hVar2;
            }
            vce.a();
            return null;
        } catch (InstantiationException e2) {
            t6a.q(e2);
            return null;
        }
    }

    public static Object i(Method method, g4h g4hVar, Object... objArr) {
        try {
            return method.invoke(g4hVar, objArr);
        } catch (IllegalAccessException e) {
            wte.i("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            wte.i("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void k(Class cls, g4h g4hVar) {
        g4hVar.j();
        zzb.put(cls, g4hVar);
    }

    @Override // vtg
    public final int b(cdh cdhVar) {
        if (m()) {
            int f = cdhVar.f(this);
            if (f >= 0) {
                return f;
            }
            vce.b(emb.j(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = cdhVar.f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | f2;
            return f2;
        }
        vce.b(emb.j(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int f = kch.c.a(getClass()).f(this);
            if (f >= 0) {
                return f;
            }
            vce.b(emb.j(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = kch.c.a(getClass()).f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | f2;
            return f2;
        }
        vce.b(emb.j(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return kch.c.a(getClass()).c(this, (g4h) obj);
    }

    public final i2h f() {
        return (i2h) d(5);
    }

    public final i2h g() {
        i2h i2hVar = (i2h) d(5);
        if (!i2hVar.a.equals(this)) {
            if (!i2hVar.b.m()) {
                g4h g4hVar = (g4h) i2hVar.a.d(4);
                kch.c.a(g4hVar.getClass()).zzg(g4hVar, i2hVar.b);
                i2hVar.b = g4hVar;
            }
            g4h g4hVar2 = i2hVar.b;
            kch.c.a(g4hVar2.getClass()).zzg(g4hVar2, this);
        }
        return i2hVar;
    }

    public final int hashCode() {
        if (m()) {
            return kch.c.a(getClass()).d(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int d = kch.c.a(getClass()).d(this);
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
        char[] cArr = ibh.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        ibh.c(this, sb, 0);
        return sb.toString();
    }
}

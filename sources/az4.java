// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class az4 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, az4> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected akc unknownFields;

    public az4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = akc.f;
    }

    public static az4 d(Class cls) {
        az4 az4Var = defaultInstanceMap.get(cls);
        if (az4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                az4Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                wu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (az4Var != null) {
            return az4Var;
        }
        try {
            az4 az4Var2 = (az4) ((az4) lkc.a.allocateInstance(cls)).c(6);
            if (az4Var2 != null) {
                defaultInstanceMap.put(cls, az4Var2);
                return az4Var2;
            }
            trb.a();
            return null;
        } catch (InstantiationException e2) {
            kja.l(e2);
            return null;
        }
    }

    public static Object e(Method method, az4 az4Var, Object... objArr) {
        try {
            return method.invoke(az4Var, objArr);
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

    public static final boolean f(az4 az4Var, boolean z) {
        byte byteValue = ((Byte) az4Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        u59 u59Var = u59.c;
        u59Var.getClass();
        boolean d = u59Var.a(az4Var.getClass()).d(az4Var);
        if (z) {
            az4Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, az4 az4Var) {
        az4Var.h();
        defaultInstanceMap.put(cls, az4Var);
    }

    @Override // p3
    public final int a(d3a d3aVar) {
        int g;
        int g2;
        if (g()) {
            if (d3aVar == null) {
                u59 u59Var = u59.c;
                u59Var.getClass();
                g2 = u59Var.a(getClass()).g(this);
            } else {
                g2 = d3aVar.g(this);
            }
            if (g2 >= 0) {
                return g2;
            }
            trb.b(qs9.j(g2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & ConnectionsManager.DEFAULT_DATACENTER_ID) != Integer.MAX_VALUE) {
            return i & ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (d3aVar == null) {
            u59 u59Var2 = u59.c;
            u59Var2.getClass();
            g = u59Var2.a(getClass()).g(this);
        } else {
            g = d3aVar.g(this);
        }
        k(g);
        return g;
    }

    @Override // p3
    public final void b(jn2 jn2Var) {
        u59 u59Var = u59.c;
        u59Var.getClass();
        d3a a = u59Var.a(getClass());
        yi9 yi9Var = jn2Var.a;
        if (yi9Var == null) {
            yi9Var = new yi9();
            Charset charset = zx5.a;
            yi9Var.a = jn2Var;
            jn2Var.a = yi9Var;
        }
        a.i(this, yi9Var);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        u59 u59Var = u59.c;
        u59Var.getClass();
        return u59Var.a(getClass()).e(this, (az4) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final int hashCode() {
        if (g()) {
            u59 u59Var = u59.c;
            u59Var.getClass();
            return u59Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        u59 u59Var2 = u59.c;
        u59Var2.getClass();
        int f = u59Var2.a(getClass()).f(this);
        this.memoizedHashCode = f;
        return f;
    }

    public final az4 i() {
        return (az4) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        } else {
            trb.b(qs9.j(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = oa7.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        oa7.c(this, sb, 0);
        return sb.toString();
    }
}

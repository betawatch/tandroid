// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class by4 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, by4> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected hhc unknownFields;

    public by4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = hhc.f;
    }

    public static by4 d(Class cls) {
        by4 by4Var = defaultInstanceMap.get(cls);
        if (by4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                by4Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                zt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (by4Var != null) {
            return by4Var;
        }
        try {
            by4 by4Var2 = (by4) ((by4) shc.a.allocateInstance(cls)).c(6);
            if (by4Var2 != null) {
                defaultInstanceMap.put(cls, by4Var2);
                return by4Var2;
            }
            xob.b();
            return null;
        } catch (InstantiationException e2) {
            rla.l(e2);
            return null;
        }
    }

    public static Object e(Method method, by4 by4Var, Object... objArr) {
        try {
            return method.invoke(by4Var, objArr);
        } catch (IllegalAccessException e) {
            ucc.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            ucc.g("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static final boolean f(by4 by4Var, boolean z) {
        byte byteValue = ((Byte) by4Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        f39 f39Var = f39.c;
        f39Var.getClass();
        boolean d = f39Var.a(by4Var.getClass()).d(by4Var);
        if (z) {
            by4Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, by4 by4Var) {
        by4Var.h();
        defaultInstanceMap.put(cls, by4Var);
    }

    @Override // p3
    public final int a(w0a w0aVar) {
        int g;
        int g2;
        if (g()) {
            if (w0aVar == null) {
                f39 f39Var = f39.c;
                f39Var.getClass();
                g2 = f39Var.a(getClass()).g(this);
            } else {
                g2 = w0aVar.g(this);
            }
            if (g2 >= 0) {
                return g2;
            }
            xob.c(io9.j(g2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & ConnectionsManager.DEFAULT_DATACENTER_ID) != Integer.MAX_VALUE) {
            return i & ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (w0aVar == null) {
            f39 f39Var2 = f39.c;
            f39Var2.getClass();
            g = f39Var2.a(getClass()).g(this);
        } else {
            g = w0aVar.g(this);
        }
        k(g);
        return g;
    }

    @Override // p3
    public final void b(om2 om2Var) {
        f39 f39Var = f39.c;
        f39Var.getClass();
        w0a a = f39Var.a(getClass());
        p35 p35Var = om2Var.a;
        if (p35Var == null) {
            p35Var = new p35(om2Var);
        }
        a.i(this, p35Var);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        f39 f39Var = f39.c;
        f39Var.getClass();
        return f39Var.a(getClass()).e(this, (by4) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final int hashCode() {
        if (g()) {
            f39 f39Var = f39.c;
            f39Var.getClass();
            return f39Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        f39 f39Var2 = f39.c;
        f39Var2.getClass();
        int f = f39Var2.a(getClass()).f(this);
        this.memoizedHashCode = f;
        return f;
    }

    public final by4 i() {
        return (by4) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        } else {
            xob.c(io9.j(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = r87.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        r87.c(this, sb, 0);
        return sb.toString();
    }
}

// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class rx4 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, rx4> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected rfc unknownFields;

    public rx4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = rfc.f;
    }

    public static rx4 d(Class cls) {
        rx4 rx4Var = defaultInstanceMap.get(cls);
        if (rx4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                rx4Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                xt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (rx4Var != null) {
            return rx4Var;
        }
        try {
            rx4 rx4Var2 = (rx4) ((rx4) cgc.a.allocateInstance(cls)).c(6);
            if (rx4Var2 != null) {
                defaultInstanceMap.put(cls, rx4Var2);
                return rx4Var2;
            }
            jnb.c();
            return null;
        } catch (InstantiationException e2) {
            bqa.k(e2);
            return null;
        }
    }

    public static Object e(Method method, rx4 rx4Var, Object... objArr) {
        try {
            return method.invoke(rx4Var, objArr);
        } catch (IllegalAccessException e) {
            qkc.f("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            qkc.f("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static final boolean f(rx4 rx4Var, boolean z) {
        byte byteValue = ((Byte) rx4Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        x19 x19Var = x19.c;
        x19Var.getClass();
        boolean d = x19Var.a(rx4Var.getClass()).d(rx4Var);
        if (z) {
            rx4Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, rx4 rx4Var) {
        rx4Var.h();
        defaultInstanceMap.put(cls, rx4Var);
    }

    @Override // p3
    public final int a(oz9 oz9Var) {
        int g;
        int g2;
        if (g()) {
            if (oz9Var == null) {
                x19 x19Var = x19.c;
                x19Var.getClass();
                g2 = x19Var.a(getClass()).g(this);
            } else {
                g2 = oz9Var.g(this);
            }
            if (g2 >= 0) {
                return g2;
            }
            jnb.g(cn9.k(g2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & ConnectionsManager.DEFAULT_DATACENTER_ID) != Integer.MAX_VALUE) {
            return i & ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (oz9Var == null) {
            x19 x19Var2 = x19.c;
            x19Var2.getClass();
            g = x19Var2.a(getClass()).g(this);
        } else {
            g = oz9Var.g(this);
        }
        k(g);
        return g;
    }

    @Override // p3
    public final void b(om2 om2Var) {
        x19 x19Var = x19.c;
        x19Var.getClass();
        oz9 a = x19Var.a(getClass());
        uu2 uu2Var = om2Var.a;
        if (uu2Var == null) {
            uu2Var = new uu2();
            Charset charset = jv5.a;
            uu2Var.a = om2Var;
            om2Var.a = uu2Var;
        }
        a.i(this, uu2Var);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        x19 x19Var = x19.c;
        x19Var.getClass();
        return x19Var.a(getClass()).e(this, (rx4) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final int hashCode() {
        if (g()) {
            x19 x19Var = x19.c;
            x19Var.getClass();
            return x19Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        x19 x19Var2 = x19.c;
        x19Var2.getClass();
        int f = x19Var2.a(getClass()).f(this);
        this.memoizedHashCode = f;
        return f;
    }

    public final rx4 i() {
        return (rx4) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        } else {
            jnb.g(cn9.k(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = f87.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        f87.c(this, sb, 0);
        return sb.toString();
    }
}

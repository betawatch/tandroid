// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class ly4 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, ly4> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected iic unknownFields;

    public ly4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = iic.f;
    }

    public static ly4 d(Class cls) {
        ly4 ly4Var = defaultInstanceMap.get(cls);
        if (ly4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                ly4Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                hu3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (ly4Var != null) {
            return ly4Var;
        }
        try {
            ly4 ly4Var2 = (ly4) ((ly4) tic.a.allocateInstance(cls)).c(6);
            if (ly4Var2 != null) {
                defaultInstanceMap.put(cls, ly4Var2);
                return ly4Var2;
            }
            bqb.b();
            return null;
        } catch (InstantiationException e2) {
            zma.k(e2);
            return null;
        }
    }

    public static Object e(Method method, ly4 ly4Var, Object... objArr) {
        try {
            return method.invoke(ly4Var, objArr);
        } catch (IllegalAccessException e) {
            ffc.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            ffc.g("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static final boolean f(ly4 ly4Var, boolean z) {
        byte byteValue = ((Byte) ly4Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        z49 z49Var = z49.c;
        z49Var.getClass();
        boolean d = z49Var.a(ly4Var.getClass()).d(ly4Var);
        if (z) {
            ly4Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, ly4 ly4Var) {
        ly4Var.h();
        defaultInstanceMap.put(cls, ly4Var);
    }

    @Override // p3
    public final int a(c2a c2aVar) {
        int h;
        int h2;
        if (g()) {
            if (c2aVar == null) {
                z49 z49Var = z49.c;
                z49Var.getClass();
                h2 = z49Var.a(getClass()).h(this);
            } else {
                h2 = c2aVar.h(this);
            }
            if (h2 >= 0) {
                return h2;
            }
            bqb.d(op9.k(h2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & ConnectionsManager.DEFAULT_DATACENTER_ID) != Integer.MAX_VALUE) {
            return i & ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (c2aVar == null) {
            z49 z49Var2 = z49.c;
            z49Var2.getClass();
            h = z49Var2.a(getClass()).h(this);
        } else {
            h = c2aVar.h(this);
        }
        k(h);
        return h;
    }

    @Override // p3
    public final void b(xm2 xm2Var) {
        z49 z49Var = z49.c;
        z49Var.getClass();
        c2a a = z49Var.a(getClass());
        xu9 xu9Var = xm2Var.a;
        if (xu9Var == null) {
            xu9Var = new xu9(xm2Var);
        }
        a.g(this, xu9Var);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        z49 z49Var = z49.c;
        z49Var.getClass();
        return z49Var.a(getClass()).e(this, (ly4) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final int hashCode() {
        if (g()) {
            z49 z49Var = z49.c;
            z49Var.getClass();
            return z49Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        z49 z49Var2 = z49.c;
        z49Var2.getClass();
        int f = z49Var2.a(getClass()).f(this);
        this.memoizedHashCode = f;
        return f;
    }

    public final ly4 i() {
        return (ly4) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        } else {
            bqb.d(op9.k(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = ca7.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        ca7.c(this, sb, 0);
        return sb.toString();
    }
}

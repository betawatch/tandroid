// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class b45 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, b45> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected sce unknownFields;

    public b45() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = sce.f;
    }

    public static b45 d(Class cls) {
        b45 b45Var = defaultInstanceMap.get(cls);
        if (b45Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                b45Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                av3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (b45Var != null) {
            return b45Var;
        }
        try {
            b45 b45Var2 = (b45) ((b45) fde.a.allocateInstance(cls)).c(6);
            if (b45Var2 != null) {
                defaultInstanceMap.put(cls, b45Var2);
                return b45Var2;
            }
            ujd.a();
            return null;
        } catch (InstantiationException e2) {
            pfa.r(e2);
            return null;
        }
    }

    public static Object e(Method method, b45 b45Var, Object... objArr) {
        try {
            return method.invoke(b45Var, objArr);
        } catch (IllegalAccessException e) {
            mvd.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            mvd.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static final boolean f(b45 b45Var, boolean z) {
        byte byteValue = ((Byte) b45Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        cd9 cd9Var = cd9.c;
        cd9Var.getClass();
        boolean d = cd9Var.a(b45Var.getClass()).d(b45Var);
        if (z) {
            b45Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, b45 b45Var) {
        b45Var.h();
        defaultInstanceMap.put(cls, b45Var);
    }

    @Override // p3
    public final int a(cba cbaVar) {
        int h;
        int h2;
        if (g()) {
            if (cbaVar == null) {
                cd9 cd9Var = cd9.c;
                cd9Var.getClass();
                h2 = cd9Var.a(getClass()).h(this);
            } else {
                h2 = cbaVar.h(this);
            }
            if (h2 >= 0) {
                return h2;
            }
            ujd.b(uwb.i(h2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & ConnectionsManager.DEFAULT_DATACENTER_ID) != Integer.MAX_VALUE) {
            return i & ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (cbaVar == null) {
            cd9 cd9Var2 = cd9.c;
            cd9Var2.getClass();
            h = cd9Var2.a(getClass()).h(this);
        } else {
            h = cbaVar.h(this);
        }
        k(h);
        return h;
    }

    @Override // p3
    public final void b(fp2 fp2Var) {
        cd9 cd9Var = cd9.c;
        cd9Var.getClass();
        cba a = cd9Var.a(getClass());
        h3a h3aVar = fp2Var.a;
        if (h3aVar == null) {
            h3aVar = new h3a(fp2Var);
        }
        a.g(this, h3aVar);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        cd9 cd9Var = cd9.c;
        cd9Var.getClass();
        return cd9Var.a(getClass()).e(this, (b45) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final int hashCode() {
        if (g()) {
            cd9 cd9Var = cd9.c;
            cd9Var.getClass();
            return cd9Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        cd9 cd9Var2 = cd9.c;
        cd9Var2.getClass();
        int f = cd9Var2.a(getClass()).f(this);
        this.memoizedHashCode = f;
        return f;
    }

    public final b45 i() {
        return (b45) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        } else {
            ujd.b(uwb.i(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = ug7.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        ug7.c(this, sb, 0);
        return sb.toString();
    }
}

// default package

import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class o5g {
    public static final Class a;
    public static final r8g b;
    public static final r8g c;
    public static final r8g d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = b(false);
        c = b(true);
        d = new r8g();
    }

    public static void a(r8g r8gVar, ftf ftfVar, ftf ftfVar2) {
        r8gVar.getClass();
        l8g l8gVar = ftfVar.zzjp;
        l8g l8gVar2 = ftfVar2.zzjp;
        if (!l8gVar2.equals(l8g.e)) {
            int i = l8gVar.a + l8gVar2.a;
            int[] copyOf = Arrays.copyOf(l8gVar.b, i);
            System.arraycopy(l8gVar2.b, 0, copyOf, l8gVar.a, l8gVar2.a);
            Object[] copyOf2 = Arrays.copyOf(l8gVar.c, i);
            System.arraycopy(l8gVar2.c, 0, copyOf2, l8gVar.a, l8gVar2.a);
            l8gVar = new l8g(i, copyOf, copyOf2, true);
        }
        ftfVar.zzjp = l8gVar;
    }

    public static r8g b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (r8g) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static boolean c(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}

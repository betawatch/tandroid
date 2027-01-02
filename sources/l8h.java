// default package

import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class l8h {
    public static final Class a;
    public static final obh b;
    public static final obh c;
    public static final obh d;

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
        d = new obh();
    }

    public static void a(obh obhVar, dwg dwgVar, dwg dwgVar2) {
        obhVar.getClass();
        ibh ibhVar = dwgVar.zzjp;
        ibh ibhVar2 = dwgVar2.zzjp;
        if (!ibhVar2.equals(ibh.e)) {
            int i = ibhVar.a + ibhVar2.a;
            int[] copyOf = Arrays.copyOf(ibhVar.b, i);
            System.arraycopy(ibhVar2.b, 0, copyOf, ibhVar.a, ibhVar2.a);
            Object[] copyOf2 = Arrays.copyOf(ibhVar.c, i);
            System.arraycopy(ibhVar2.c, 0, copyOf2, ibhVar.a, ibhVar2.a);
            ibhVar = new ibh(i, copyOf, copyOf2, true);
        }
        dwgVar.zzjp = ibhVar;
    }

    public static obh b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (obh) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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

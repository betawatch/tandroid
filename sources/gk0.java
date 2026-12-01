// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class gk0 {
    public Context a;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006a, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 26) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0071, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 34) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int b(kq4 kq4Var) {
        String str = kq4Var.t;
        if (str == null || !pj7.k(str)) {
            return sw6.a(0, 0, 0, 0);
        }
        String str2 = kq4Var.t;
        String str3 = jhc.a;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return sw6.a(4, 0, 0, 0);
        }
        return sw6.a(1, 0, 0, 0);
    }

    public final a73 a() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        a73 a73Var = new a73();
        a73Var.a = yq3.a(sjd.a);
        pt5 pt5Var = new pt5(context);
        a73Var.b = pt5Var;
        a73Var.c = yq3.a(new ap4((Object) pt5Var, (Object) new f33(pt5Var, (byte) 0), (byte) 11));
        pt5 pt5Var2 = a73Var.b;
        a73Var.d = new f33(pt5Var2, (byte) 2);
        m19 a = yq3.a(new jl4(a73Var.d, yq3.a(new f33(pt5Var2, (byte) 1)), (byte) 23));
        a73Var.e = a;
        qcf qcfVar = new qcf((byte) 25);
        pt5 pt5Var3 = a73Var.b;
        gs9 gs9Var = new gs9((Object) pt5Var3, (Object) a, (Object) qcfVar, (byte) 3);
        m19 m19Var = a73Var.a;
        m19 m19Var2 = a73Var.c;
        a73Var.f = yq3.a(new gs9((Object) new dn2(m19Var, m19Var2, gs9Var, a, a, (byte) 4), (Object) new t2c(pt5Var3, m19Var2, a, gs9Var, m19Var, a, a), (Object) new d4d(m19Var, a, gs9Var, a, (byte) 19), (byte) 10));
        return a73Var;
    }
}

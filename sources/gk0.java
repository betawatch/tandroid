// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
    public static int b(jq4 jq4Var) {
        String str = jq4Var.t;
        if (str == null || !pj7.k(str)) {
            return rw6.a(0, 0, 0, 0);
        }
        String str2 = jq4Var.t;
        String str3 = mhc.a;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return rw6.a(4, 0, 0, 0);
        }
        return rw6.a(1, 0, 0, 0);
    }

    public final a73 a() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        a73 a73Var = new a73();
        a73Var.a = xq3.a(tjd.a);
        ot5 ot5Var = new ot5(context);
        a73Var.b = ot5Var;
        a73Var.c = xq3.a(new zo4((Object) ot5Var, (Object) new f33(ot5Var, (byte) 0), (byte) 11));
        ot5 ot5Var2 = a73Var.b;
        a73Var.d = new f33(ot5Var2, (byte) 2);
        n19 a = xq3.a(new jl4(a73Var.d, xq3.a(new f33(ot5Var2, (byte) 1)), (byte) 23));
        a73Var.e = a;
        rcf rcfVar = new rcf((byte) 25);
        ot5 ot5Var3 = a73Var.b;
        is9 is9Var = new is9((Object) ot5Var3, (Object) a, (Object) rcfVar, (byte) 3);
        n19 n19Var = a73Var.a;
        n19 n19Var2 = a73Var.c;
        a73Var.f = xq3.a(new is9((Object) new dn2(n19Var, n19Var2, is9Var, a, a, (byte) 4), (Object) new v2c(ot5Var3, n19Var2, a, is9Var, n19Var, a, a), (Object) new e4d(n19Var, a, is9Var, a, (byte) 19), (byte) 10));
        return a73Var;
    }
}

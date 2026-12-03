// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class uk0 {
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
    public static int b(er4 er4Var) {
        String str = er4Var.t;
        if (str == null || !jk7.k(str)) {
            return x07.a(0, 0, 0, 0);
        }
        String str2 = er4Var.t;
        String str3 = hic.a;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return x07.a(4, 0, 0, 0);
        }
        return x07.a(1, 0, 0, 0);
    }

    public final u73 a() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        u73 u73Var = new u73();
        u73Var.a = sr3.a(skd.a);
        oz3 oz3Var = new oz3((Object) context, (byte) 13);
        u73Var.b = oz3Var;
        u73Var.c = sr3.a(new up4((Object) oz3Var, (Object) new z33(oz3Var, (byte) 0), (byte) 11));
        oz3 oz3Var2 = u73Var.b;
        u73Var.d = new yc9((Object) oz3Var2, (byte) 5);
        e29 a = sr3.a(new em4(u73Var.d, sr3.a(new z33(oz3Var2, (byte) 1)), (byte) 23));
        u73Var.e = a;
        qdf qdfVar = new qdf((byte) 25);
        oz3 oz3Var3 = u73Var.b;
        ys9 ys9Var = new ys9((Object) oz3Var3, (Object) a, (Object) qdfVar, (byte) 3);
        e29 e29Var = u73Var.a;
        e29 e29Var2 = u73Var.c;
        u73Var.f = sr3.a(new ys9((Object) new sn2(e29Var, e29Var2, ys9Var, a, a, (byte) 4), (Object) new o3c(oz3Var3, e29Var2, a, ys9Var, e29Var, a, a), (Object) new d5d(e29Var, a, ys9Var, a, (byte) 19), (byte) 10));
        return u73Var;
    }
}

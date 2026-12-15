// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gl0 implements jfd {
    public Context a;

    public gl0(Context context, byte b) {
        switch (b) {
            case 2:
                this.a = context;
                break;
            default:
                context.getClass();
                this.a = context;
                break;
        }
    }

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
    public static int c(is4 is4Var) {
        String str = is4Var.t;
        if (str == null || !um7.k(str)) {
            return e37.a(0, 0, 0, 0);
        }
        String str2 = is4Var.t;
        String str3 = pmc.a;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return e37.a(4, 0, 0, 0);
        }
        return e37.a(1, 0, 0, 0);
    }

    @Override // nfd
    public final Object a() {
        return this.a;
    }

    public final p83 b() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        p83 p83Var = new p83();
        p83Var.a = qs3.a(dpd.a);
        pd3 pd3Var = new pd3(context, (byte) 16);
        p83Var.b = pd3Var;
        p83Var.c = qs3.a(new yt4((Object) pd3Var, (Object) new u43(pd3Var, (byte) 0), (byte) 10));
        pd3 pd3Var2 = p83Var.b;
        p83Var.d = new s89((Object) pd3Var2, (byte) 7);
        a69 a = qs3.a(new yt4((Object) p83Var.d, (Object) qs3.a(new u43(pd3Var2, (byte) 1)), (byte) 26));
        p83Var.e = a;
        aif aifVar = new aif((byte) 25);
        pd3 pd3Var3 = p83Var.b;
        cn9 cn9Var = new cn9(pd3Var3, a, aifVar, false, (byte) 5);
        a69 a69Var = p83Var.a;
        a69 a69Var2 = p83Var.c;
        p83Var.f = qs3.a(new cn9(new mo2(a69Var, a69Var2, cn9Var, a, a, (byte) 4), new z7c(pd3Var3, a69Var2, a, cn9Var, a69Var, a, a), new aia(a69Var, a, cn9Var, a, false, (byte) 20), false, (byte) 12));
        return p83Var;
    }
}

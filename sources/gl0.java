// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gl0 implements lfd {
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
        if (str == null || !wm7.k(str)) {
            return g37.a(0, 0, 0, 0);
        }
        String str2 = is4Var.t;
        String str3 = smc.a;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return g37.a(4, 0, 0, 0);
        }
        return g37.a(1, 0, 0, 0);
    }

    @Override // pfd
    public final Object a() {
        return this.a;
    }

    public final p83 b() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        p83 p83Var = new p83();
        p83Var.a = qs3.a(fpd.a);
        pd3 pd3Var = new pd3(context, (byte) 16);
        p83Var.b = pd3Var;
        p83Var.c = qs3.a(new yt4((Object) pd3Var, (Object) new u43(pd3Var, (byte) 0), (byte) 10));
        pd3 pd3Var2 = p83Var.b;
        p83Var.d = new u89((Object) pd3Var2, (byte) 7);
        c69 a = qs3.a(new yt4((Object) p83Var.d, (Object) qs3.a(new u43(pd3Var2, (byte) 1)), (byte) 26));
        p83Var.e = a;
        cif cifVar = new cif((byte) 25);
        pd3 pd3Var3 = p83Var.b;
        en9 en9Var = new en9(pd3Var3, a, cifVar, false, (byte) 5);
        c69 c69Var = p83Var.a;
        c69 c69Var2 = p83Var.c;
        p83Var.f = qs3.a(new en9(new mo2(c69Var, c69Var2, en9Var, a, a, (byte) 4), new b8c(pd3Var3, c69Var2, a, en9Var, c69Var, a, a), new cia(c69Var, a, en9Var, a, false, (byte) 20), false, (byte) 12));
        return p83Var;
    }
}

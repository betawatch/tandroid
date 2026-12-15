// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gl0 implements hfd {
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
    public static int c(hs4 hs4Var) {
        String str = hs4Var.t;
        if (str == null || !tm7.k(str)) {
            return d37.a(0, 0, 0, 0);
        }
        String str2 = hs4Var.t;
        String str3 = nmc.a;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return d37.a(4, 0, 0, 0);
        }
        return d37.a(1, 0, 0, 0);
    }

    @Override // lfd
    public final Object a() {
        return this.a;
    }

    public final p83 b() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        p83 p83Var = new p83();
        p83Var.a = ps3.a(bpd.a);
        pd3 pd3Var = new pd3(context, (byte) 16);
        p83Var.b = pd3Var;
        p83Var.c = ps3.a(new xt4((Object) pd3Var, (Object) new u43(pd3Var, (byte) 0), (byte) 10));
        pd3 pd3Var2 = p83Var.b;
        p83Var.d = new r89((Object) pd3Var2, (byte) 7);
        z59 a = ps3.a(new xt4((Object) p83Var.d, (Object) ps3.a(new u43(pd3Var2, (byte) 1)), (byte) 26));
        p83Var.e = a;
        yhf yhfVar = new yhf((byte) 25);
        pd3 pd3Var3 = p83Var.b;
        bn9 bn9Var = new bn9(pd3Var3, a, yhfVar, false, (byte) 5);
        z59 z59Var = p83Var.a;
        z59 z59Var2 = p83Var.c;
        p83Var.f = ps3.a(new bn9(new mo2(z59Var, z59Var2, bn9Var, a, a, (byte) 4), new x7c(pd3Var3, z59Var2, a, bn9Var, z59Var, a, a), new zha(z59Var, a, bn9Var, a, false, (byte) 20), false, (byte) 12));
        return p83Var;
    }
}

// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class tk0 {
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
    public static int b(cr4 cr4Var) {
        String str = cr4Var.t;
        if (str == null || !ik7.k(str)) {
            return my6.a(0, 0, 0, 0);
        }
        String str2 = cr4Var.t;
        String str3 = gic.a;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return my6.a(4, 0, 0, 0);
        }
        return my6.a(1, 0, 0, 0);
    }

    public final t73 a() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        t73 t73Var = new t73();
        t73Var.a = rr3.a(skd.a);
        nz3 nz3Var = new nz3((Object) context, (byte) 13);
        t73Var.b = nz3Var;
        t73Var.c = rr3.a(new sp4((Object) nz3Var, (Object) new y33(nz3Var, (byte) 0), (byte) 11));
        nz3 nz3Var2 = t73Var.b;
        t73Var.d = new xc9((Object) nz3Var2, (byte) 5);
        d29 a = rr3.a(new dm4(t73Var.d, rr3.a(new y33(nz3Var2, (byte) 1)), (byte) 23));
        t73Var.e = a;
        qdf qdfVar = new qdf((byte) 25);
        nz3 nz3Var3 = t73Var.b;
        xs9 xs9Var = new xs9((Object) nz3Var3, (Object) a, (Object) qdfVar, (byte) 3);
        d29 d29Var = t73Var.a;
        d29 d29Var2 = t73Var.c;
        t73Var.f = rr3.a(new xs9((Object) new rn2(d29Var, d29Var2, xs9Var, a, a, (byte) 4), (Object) new n3c(nz3Var3, d29Var2, a, xs9Var, d29Var, a, a), (Object) new c5d(d29Var, a, xs9Var, a, (byte) 19), (byte) 10));
        return t73Var;
    }
}

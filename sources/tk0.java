// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
    public static int b(dr4 dr4Var) {
        String str = dr4Var.t;
        if (str == null || !jk7.k(str)) {
            return ny6.a(0, 0, 0, 0);
        }
        String str2 = dr4Var.t;
        String str3 = hic.a;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return ny6.a(4, 0, 0, 0);
        }
        return ny6.a(1, 0, 0, 0);
    }

    public final t73 a() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        t73 t73Var = new t73();
        t73Var.a = rr3.a(tkd.a);
        nz3 nz3Var = new nz3((Object) context, (byte) 13);
        t73Var.b = nz3Var;
        t73Var.c = rr3.a(new tp4((Object) nz3Var, (Object) new y33(nz3Var, (byte) 0), (byte) 11));
        nz3 nz3Var2 = t73Var.b;
        t73Var.d = new yc9((Object) nz3Var2, (byte) 5);
        e29 a = rr3.a(new em4(t73Var.d, rr3.a(new y33(nz3Var2, (byte) 1)), (byte) 23));
        t73Var.e = a;
        rdf rdfVar = new rdf((byte) 25);
        nz3 nz3Var3 = t73Var.b;
        ys9 ys9Var = new ys9((Object) nz3Var3, (Object) a, (Object) rdfVar, (byte) 3);
        e29 e29Var = t73Var.a;
        e29 e29Var2 = t73Var.c;
        t73Var.f = rr3.a(new ys9((Object) new rn2(e29Var, e29Var2, ys9Var, a, a, (byte) 4), (Object) new o3c(nz3Var3, e29Var2, a, ys9Var, e29Var, a, a), (Object) new d5d(e29Var, a, ys9Var, a, (byte) 19), (byte) 10));
        return t73Var;
    }
}

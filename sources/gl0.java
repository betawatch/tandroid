// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class gl0 implements yed {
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
    public static int c(fs4 fs4Var) {
        String str = fs4Var.t;
        if (str == null || !qm7.k(str)) {
            return a37.a(0, 0, 0, 0);
        }
        String str2 = fs4Var.t;
        String str3 = gmc.a;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return a37.a(4, 0, 0, 0);
        }
        return a37.a(1, 0, 0, 0);
    }

    @Override // cfd
    public final Object a() {
        return this.a;
    }

    public final p83 b() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        p83 p83Var = new p83();
        p83Var.a = ns3.a(rod.a);
        pd3 pd3Var = new pd3(context, (byte) 16);
        p83Var.b = pd3Var;
        p83Var.c = ns3.a(new vt4((Object) pd3Var, (Object) new u43(pd3Var, (byte) 0), (byte) 10));
        pd3 pd3Var2 = p83Var.b;
        p83Var.d = new o89((Object) pd3Var2, (byte) 7);
        w59 a = ns3.a(new vt4((Object) p83Var.d, (Object) ns3.a(new u43(pd3Var2, (byte) 1)), (byte) 26));
        p83Var.e = a;
        ohf ohfVar = new ohf((byte) 25);
        pd3 pd3Var3 = p83Var.b;
        ym9 ym9Var = new ym9(pd3Var3, a, ohfVar, false, (byte) 5);
        w59 w59Var = p83Var.a;
        w59 w59Var2 = p83Var.c;
        p83Var.f = ns3.a(new ym9(new mo2(w59Var, w59Var2, ym9Var, a, a, (byte) 4), new q7c(pd3Var3, w59Var2, a, ym9Var, w59Var, a, a), new wha(w59Var, a, ym9Var, a, false, (byte) 20), false, (byte) 12));
        return p83Var;
    }
}

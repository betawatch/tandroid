// default package

import android.content.Context;
import android.content.pm.PackageInfo;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class uk0 implements ocd {
    public Context a;

    public /* synthetic */ uk0(Context context, boolean z) {
        this.a = context;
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
    public static int d(mr4 mr4Var) {
        String str = mr4Var.t;
        if (str == null || !uk7.k(str)) {
            return wx6.a(0, 0, 0, 0);
        }
        String str2 = mr4Var.t;
        String str3 = wjc.a;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return wx6.a(4, 0, 0, 0);
        }
        return wx6.a(1, 0, 0, 0);
    }

    @Override // scd
    public final Object a() {
        return this.a;
    }

    public final t73 b() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        t73 t73Var = new t73();
        t73Var.a = tr3.a(imd.a);
        su5 su5Var = new su5(context);
        t73Var.b = su5Var;
        t73Var.c = tr3.a(new cq4((Object) su5Var, (Object) new y33(su5Var, (byte) 0), (byte) 11));
        su5 su5Var2 = t73Var.b;
        t73Var.d = new mc9((Object) su5Var2, (byte) 6);
        l39 a = tr3.a(new nm4(t73Var.d, tr3.a(new y33(su5Var2, (byte) 1)), (byte) 23));
        t73Var.e = a;
        fff fffVar = new fff((byte) 25);
        su5 su5Var3 = t73Var.b;
        du9 du9Var = new du9((Object) su5Var3, (Object) a, (Object) fffVar, (byte) 3);
        l39 l39Var = t73Var.a;
        l39 l39Var2 = t73Var.c;
        t73Var.f = tr3.a(new du9((Object) new rn2(l39Var, l39Var2, du9Var, a, a, (byte) 4), (Object) new c5c(su5Var3, l39Var2, a, du9Var, l39Var, a, a), (Object) new s6d(l39Var, a, du9Var, a, (byte) 19), (byte) 10));
        return t73Var;
    }

    public final PackageInfo c(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }
}

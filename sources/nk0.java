// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class nk0 {
    public Context a;

    public nk0(Context context) {
        this.a = context.getApplicationContext();
    }

    public final k83 a() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        k83 k83Var = new k83();
        k83Var.a = ts3.a(fsd.a);
        lx5 lx5Var = new lx5(context);
        k83Var.b = lx5Var;
        k83Var.c = ts3.a(new xq4((Object) lx5Var, (Object) new q43(lx5Var, (byte) 0), (byte) 11));
        lx5 lx5Var2 = k83Var.b;
        k83Var.d = new k59((Object) lx5Var2, (byte) 8);
        w79 a = ts3.a(new fn4(k83Var.d, ts3.a(new q43(lx5Var2, (byte) 1)), (byte) 23));
        k83Var.e = a;
        llf llfVar = new llf((byte) 25);
        lx5 lx5Var3 = k83Var.b;
        on9 on9Var = new on9((Object) lx5Var3, (Object) a, (Object) llfVar, (byte) 6);
        w79 w79Var = k83Var.a;
        w79 w79Var2 = k83Var.c;
        k83Var.f = ts3.a(new on9((Object) new ko2(w79Var, w79Var2, on9Var, a, a, (byte) 3), (Object) new gt2(lx5Var3, w79Var2, a, on9Var, w79Var, a, a), (Object) new yja(w79Var, a, on9Var, a, false, (byte) 20), (byte) 14));
        return k83Var;
    }
}

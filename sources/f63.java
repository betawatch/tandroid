// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class f63 implements x8d {
    public Context a;

    public f63(Context context) {
        this.a = context;
    }

    @Override // b9d
    public final Object a() {
        return this.a;
    }

    public final g63 b() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        g63 g63Var = new g63();
        g63Var.a = dq3.a(pid.a);
        rs5 rs5Var = new rs5(context);
        g63Var.b = rs5Var;
        g63Var.c = dq3.a(new wn4((Object) rs5Var, (Object) new l23(rs5Var, (byte) 0), (byte) 12));
        rs5 rs5Var2 = g63Var.b;
        g63Var.d = new du8((Object) rs5Var2, (byte) 9);
        j09 a = dq3.a(new ao4(g63Var.d, dq3.a(new l23(rs5Var2, (byte) 1)), (byte) 21));
        g63Var.e = a;
        obf obfVar = new obf((byte) 25);
        rs5 rs5Var3 = g63Var.b;
        er9 er9Var = new er9((Object) rs5Var3, (Object) a, (Object) obfVar, (byte) 3);
        j09 j09Var = g63Var.a;
        j09 j09Var2 = g63Var.c;
        g63Var.f = dq3.a(new er9((Object) new km2(j09Var, j09Var2, er9Var, a, a, (byte) 4), (Object) new m1c(rs5Var3, j09Var2, a, er9Var, j09Var, a, a), (Object) new a3d(j09Var, a, er9Var, a, (byte) 19), (byte) 10));
        return g63Var;
    }
}

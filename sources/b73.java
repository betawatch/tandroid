// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class b73 implements r7d {
    public Context a;

    public b73(Context context) {
        this.a = context;
    }

    @Override // v7d
    public final Object a() {
        return this.a;
    }

    public final c73 b() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        c73 c73Var = new c73();
        c73Var.a = xq3.a(jhd.a);
        js5 js5Var = new js5(context);
        c73Var.b = js5Var;
        c73Var.c = xq3.a(new do4((Object) js5Var, (Object) new h33(js5Var, (byte) 0), (byte) 11));
        js5 js5Var2 = c73Var.b;
        c73Var.d = new et8((Object) js5Var2, (byte) 9);
        jz8 a = xq3.a(new pk4(c73Var.d, xq3.a(new h33(js5Var2, (byte) 1)), (byte) 23));
        c73Var.e = a;
        iaf iafVar = new iaf((byte) 25);
        js5 js5Var3 = c73Var.b;
        gq9 gq9Var = new gq9((Object) js5Var3, (Object) a, (Object) iafVar, (byte) 3);
        jz8 jz8Var = c73Var.a;
        jz8 jz8Var2 = c73Var.c;
        hn2 hn2Var = new hn2(jz8Var, jz8Var2, gq9Var, a, a, (byte) 5);
        ds2 ds2Var = new ds2();
        ds2Var.a = js5Var3;
        ds2Var.b = jz8Var2;
        ds2Var.c = a;
        ds2Var.d = gq9Var;
        ds2Var.e = jz8Var;
        ds2Var.f = a;
        ds2Var.h = a;
        c73Var.f = xq3.a(new gq9((Object) hn2Var, (Object) ds2Var, (Object) new t1d(jz8Var, a, gq9Var, a, (byte) 19), (byte) 10));
        return c73Var;
    }
}

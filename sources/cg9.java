// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cg9 extends n07 implements zf9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public yf9 l;
    public final /* synthetic */ eg9 n;
    public int j = -1;
    public int m = -1;

    public cg9(eg9 eg9Var, String str) {
        this.n = eg9Var;
        this.f = str;
    }

    @Override // zf9
    public final int a() {
        return this.m;
    }

    @Override // zf9
    public final void b(yf9 yf9Var) {
        bg9 bg9Var = new bg9(this);
        this.l = yf9Var;
        int i = yf9Var.e;
        yf9Var.e = i + 1;
        int i2 = yf9Var.d;
        yf9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        yf9Var.b(11, i2, i, null, bundle);
        yf9Var.n.put(i2, bg9Var);
        this.m = i;
        if (this.i) {
            yf9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                yf9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                yf9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override // zf9
    public final void c() {
        yf9 yf9Var = this.l;
        if (yf9Var != null) {
            int i = this.m;
            int i2 = yf9Var.d;
            yf9Var.d = i2 + 1;
            yf9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override // o07
    public final void d() {
        eg9 eg9Var = this.n;
        eg9Var.w.remove(this);
        c();
        eg9Var.r();
    }

    @Override // o07
    public final void e() {
        this.i = true;
        yf9 yf9Var = this.l;
        if (yf9Var != null) {
            yf9Var.a(this.m);
        }
    }

    @Override // o07
    public final void f(int i) {
        yf9 yf9Var = this.l;
        if (yf9Var != null) {
            yf9Var.c(this.m, i);
        } else {
            this.j = i;
            this.k = 0;
        }
    }

    @Override // o07
    public final void g() {
        h(0);
    }

    @Override // o07
    public final void h(int i) {
        this.i = false;
        yf9 yf9Var = this.l;
        if (yf9Var != null) {
            int i2 = this.m;
            Bundle j = ez6.j(i, "unselectReason");
            int i3 = yf9Var.d;
            yf9Var.d = i3 + 1;
            yf9Var.b(6, i3, i2, null, j);
        }
    }

    @Override // o07
    public final void i(int i) {
        yf9 yf9Var = this.l;
        if (yf9Var != null) {
            yf9Var.d(this.m, i);
        } else {
            this.k += i;
        }
    }

    @Override // n07
    public final String j() {
        return this.g;
    }

    @Override // n07
    public final String k() {
        return this.h;
    }

    @Override // n07
    public final void m(String str) {
        yf9 yf9Var = this.l;
        if (yf9Var != null) {
            int i = this.m;
            yf9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = yf9Var.d;
            yf9Var.d = i2 + 1;
            yf9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override // n07
    public final void n(String str) {
        yf9 yf9Var = this.l;
        if (yf9Var != null) {
            int i = this.m;
            yf9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = yf9Var.d;
            yf9Var.d = i2 + 1;
            yf9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override // n07
    public final void o(List list) {
        yf9 yf9Var = this.l;
        if (yf9Var != null) {
            int i = this.m;
            yf9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = yf9Var.d;
            yf9Var.d = i2 + 1;
            yf9Var.b(14, i2, i, null, bundle);
        }
    }
}

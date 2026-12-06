// default package

import android.os.Bundle;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dg9 extends o07 implements zf9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public yf9 f;
    public int g;
    public final /* synthetic */ eg9 h;

    public dg9(eg9 eg9Var, String str, String str2) {
        this.h = eg9Var;
        this.a = str;
        this.b = str2;
    }

    @Override // zf9
    public final int a() {
        return this.g;
    }

    @Override // zf9
    public final void b(yf9 yf9Var) {
        this.f = yf9Var;
        int i = yf9Var.e;
        yf9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = yf9Var.d;
        yf9Var.d = i2 + 1;
        yf9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            yf9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                yf9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                yf9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override // zf9
    public final void c() {
        yf9 yf9Var = this.f;
        if (yf9Var != null) {
            int i = this.g;
            int i2 = yf9Var.d;
            yf9Var.d = i2 + 1;
            yf9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override // o07
    public final void d() {
        eg9 eg9Var = this.h;
        eg9Var.w.remove(this);
        c();
        eg9Var.r();
    }

    @Override // o07
    public final void e() {
        this.c = true;
        yf9 yf9Var = this.f;
        if (yf9Var != null) {
            yf9Var.a(this.g);
        }
    }

    @Override // o07
    public final void f(int i) {
        yf9 yf9Var = this.f;
        if (yf9Var != null) {
            yf9Var.c(this.g, i);
        } else {
            this.d = i;
            this.e = 0;
        }
    }

    @Override // o07
    public final void g() {
        h(0);
    }

    @Override // o07
    public final void h(int i) {
        this.c = false;
        yf9 yf9Var = this.f;
        if (yf9Var != null) {
            int i2 = this.g;
            Bundle j = ez6.j(i, "unselectReason");
            int i3 = yf9Var.d;
            yf9Var.d = i3 + 1;
            yf9Var.b(6, i3, i2, null, j);
        }
    }

    @Override // o07
    public final void i(int i) {
        yf9 yf9Var = this.f;
        if (yf9Var != null) {
            yf9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}

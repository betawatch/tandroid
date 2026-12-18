// default package

import android.os.Bundle;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bp9 extends z77 implements xo9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public wo9 f;
    public int g;
    public final /* synthetic */ cp9 h;

    public bp9(cp9 cp9Var, String str, String str2) {
        this.h = cp9Var;
        this.a = str;
        this.b = str2;
    }

    @Override // xo9
    public final int a() {
        return this.g;
    }

    @Override // xo9
    public final void b(wo9 wo9Var) {
        this.f = wo9Var;
        int i = wo9Var.e;
        wo9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = wo9Var.d;
        wo9Var.d = i2 + 1;
        wo9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            wo9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                wo9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                wo9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override // xo9
    public final void c() {
        wo9 wo9Var = this.f;
        if (wo9Var != null) {
            int i = this.g;
            int i2 = wo9Var.d;
            wo9Var.d = i2 + 1;
            wo9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override // z77
    public final void d() {
        cp9 cp9Var = this.h;
        cp9Var.w.remove(this);
        c();
        cp9Var.r();
    }

    @Override // z77
    public final void e() {
        this.c = true;
        wo9 wo9Var = this.f;
        if (wo9Var != null) {
            wo9Var.a(this.g);
        }
    }

    @Override // z77
    public final void f(int i) {
        wo9 wo9Var = this.f;
        if (wo9Var != null) {
            wo9Var.c(this.g, i);
        } else {
            this.d = i;
            this.e = 0;
        }
    }

    @Override // z77
    public final void g() {
        h(0);
    }

    @Override // z77
    public final void h(int i) {
        this.c = false;
        wo9 wo9Var = this.f;
        if (wo9Var != null) {
            int i2 = this.g;
            Bundle j = le9.j(i, "unselectReason");
            int i3 = wo9Var.d;
            wo9Var.d = i3 + 1;
            wo9Var.b(6, i3, i2, null, j);
        }
    }

    @Override // z77
    public final void i(int i) {
        wo9 wo9Var = this.f;
        if (wo9Var != null) {
            wo9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}

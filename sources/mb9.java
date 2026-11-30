// default package

import android.os.Bundle;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class mb9 extends ex6 implements ib9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public hb9 f;
    public int g;
    public final /* synthetic */ nb9 h;

    public mb9(nb9 nb9Var, String str, String str2) {
        this.h = nb9Var;
        this.a = str;
        this.b = str2;
    }

    @Override // ib9
    public final int a() {
        return this.g;
    }

    @Override // ib9
    public final void b(hb9 hb9Var) {
        this.f = hb9Var;
        int i = hb9Var.e;
        hb9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = hb9Var.d;
        hb9Var.d = i2 + 1;
        hb9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            hb9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                hb9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                hb9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override // ib9
    public final void c() {
        hb9 hb9Var = this.f;
        if (hb9Var != null) {
            int i = this.g;
            int i2 = hb9Var.d;
            hb9Var.d = i2 + 1;
            hb9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override // ex6
    public final void d() {
        nb9 nb9Var = this.h;
        nb9Var.w.remove(this);
        c();
        nb9Var.r();
    }

    @Override // ex6
    public final void e() {
        this.c = true;
        hb9 hb9Var = this.f;
        if (hb9Var != null) {
            hb9Var.a(this.g);
        }
    }

    @Override // ex6
    public final void f(int i) {
        hb9 hb9Var = this.f;
        if (hb9Var != null) {
            hb9Var.c(this.g, i);
        } else {
            this.d = i;
            this.e = 0;
        }
    }

    @Override // ex6
    public final void g() {
        h(0);
    }

    @Override // ex6
    public final void h(int i) {
        this.c = false;
        hb9 hb9Var = this.f;
        if (hb9Var != null) {
            int i2 = this.g;
            Bundle j = uv6.j(i, "unselectReason");
            int i3 = hb9Var.d;
            hb9Var.d = i3 + 1;
            hb9Var.b(6, i3, i2, null, j);
        }
    }

    @Override // ex6
    public final void i(int i) {
        hb9 hb9Var = this.f;
        if (hb9Var != null) {
            hb9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}

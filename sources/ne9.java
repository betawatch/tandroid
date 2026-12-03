// default package

import android.os.Bundle;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ne9 extends wz6 implements je9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public ie9 f;
    public int g;
    public final /* synthetic */ oe9 h;

    public ne9(oe9 oe9Var, String str, String str2) {
        this.h = oe9Var;
        this.a = str;
        this.b = str2;
    }

    @Override // je9
    public final int a() {
        return this.g;
    }

    @Override // je9
    public final void b(ie9 ie9Var) {
        this.f = ie9Var;
        int i = ie9Var.e;
        ie9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = ie9Var.d;
        ie9Var.d = i2 + 1;
        ie9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            ie9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                ie9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                ie9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override // je9
    public final void c() {
        ie9 ie9Var = this.f;
        if (ie9Var != null) {
            int i = this.g;
            int i2 = ie9Var.d;
            ie9Var.d = i2 + 1;
            ie9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override // wz6
    public final void d() {
        oe9 oe9Var = this.h;
        oe9Var.w.remove(this);
        c();
        oe9Var.r();
    }

    @Override // wz6
    public final void e() {
        this.c = true;
        ie9 ie9Var = this.f;
        if (ie9Var != null) {
            ie9Var.a(this.g);
        }
    }

    @Override // wz6
    public final void f(int i) {
        ie9 ie9Var = this.f;
        if (ie9Var != null) {
            ie9Var.c(this.g, i);
        } else {
            this.d = i;
            this.e = 0;
        }
    }

    @Override // wz6
    public final void g() {
        h(0);
    }

    @Override // wz6
    public final void h(int i) {
        this.c = false;
        ie9 ie9Var = this.f;
        if (ie9Var != null) {
            int i2 = this.g;
            Bundle j = my6.j(i, "unselectReason");
            int i3 = ie9Var.d;
            ie9Var.d = i3 + 1;
            ie9Var.b(6, i3, i2, null, j);
        }
    }

    @Override // wz6
    public final void i(int i) {
        ie9 ie9Var = this.f;
        if (ie9Var != null) {
            ie9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}

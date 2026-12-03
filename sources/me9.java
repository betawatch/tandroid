// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class me9 extends vz6 implements je9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public ie9 l;
    public final /* synthetic */ oe9 n;
    public int j = -1;
    public int m = -1;

    public me9(oe9 oe9Var, String str) {
        this.n = oe9Var;
        this.f = str;
    }

    @Override // je9
    public final int a() {
        return this.m;
    }

    @Override // je9
    public final void b(ie9 ie9Var) {
        le9 le9Var = new le9(this);
        this.l = ie9Var;
        int i = ie9Var.e;
        ie9Var.e = i + 1;
        int i2 = ie9Var.d;
        ie9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        ie9Var.b(11, i2, i, null, bundle);
        ie9Var.n.put(i2, le9Var);
        this.m = i;
        if (this.i) {
            ie9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                ie9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                ie9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override // je9
    public final void c() {
        ie9 ie9Var = this.l;
        if (ie9Var != null) {
            int i = this.m;
            int i2 = ie9Var.d;
            ie9Var.d = i2 + 1;
            ie9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override // wz6
    public final void d() {
        oe9 oe9Var = this.n;
        oe9Var.w.remove(this);
        c();
        oe9Var.r();
    }

    @Override // wz6
    public final void e() {
        this.i = true;
        ie9 ie9Var = this.l;
        if (ie9Var != null) {
            ie9Var.a(this.m);
        }
    }

    @Override // wz6
    public final void f(int i) {
        ie9 ie9Var = this.l;
        if (ie9Var != null) {
            ie9Var.c(this.m, i);
        } else {
            this.j = i;
            this.k = 0;
        }
    }

    @Override // wz6
    public final void g() {
        h(0);
    }

    @Override // wz6
    public final void h(int i) {
        this.i = false;
        ie9 ie9Var = this.l;
        if (ie9Var != null) {
            int i2 = this.m;
            Bundle j = my6.j(i, "unselectReason");
            int i3 = ie9Var.d;
            ie9Var.d = i3 + 1;
            ie9Var.b(6, i3, i2, null, j);
        }
    }

    @Override // wz6
    public final void i(int i) {
        ie9 ie9Var = this.l;
        if (ie9Var != null) {
            ie9Var.d(this.m, i);
        } else {
            this.k += i;
        }
    }

    @Override // vz6
    public final String j() {
        return this.g;
    }

    @Override // vz6
    public final String k() {
        return this.h;
    }

    @Override // vz6
    public final void m(String str) {
        ie9 ie9Var = this.l;
        if (ie9Var != null) {
            int i = this.m;
            ie9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = ie9Var.d;
            ie9Var.d = i2 + 1;
            ie9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override // vz6
    public final void n(String str) {
        ie9 ie9Var = this.l;
        if (ie9Var != null) {
            int i = this.m;
            ie9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = ie9Var.d;
            ie9Var.d = i2 + 1;
            ie9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override // vz6
    public final void o(List list) {
        ie9 ie9Var = this.l;
        if (ie9Var != null) {
            int i = this.m;
            ie9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = ie9Var.d;
            ie9Var.d = i2 + 1;
            ie9Var.b(14, i2, i, null, bundle);
        }
    }
}

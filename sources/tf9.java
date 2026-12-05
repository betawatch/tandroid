// default package

import android.os.Bundle;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tf9 extends i07 implements pf9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public of9 f;
    public int g;
    public final /* synthetic */ uf9 h;

    public tf9(uf9 uf9Var, String str, String str2) {
        this.h = uf9Var;
        this.a = str;
        this.b = str2;
    }

    @Override // pf9
    public final int a() {
        return this.g;
    }

    @Override // pf9
    public final void b(of9 of9Var) {
        this.f = of9Var;
        int i = of9Var.e;
        of9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = of9Var.d;
        of9Var.d = i2 + 1;
        of9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            of9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                of9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                of9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override // pf9
    public final void c() {
        of9 of9Var = this.f;
        if (of9Var != null) {
            int i = this.g;
            int i2 = of9Var.d;
            of9Var.d = i2 + 1;
            of9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override // i07
    public final void d() {
        uf9 uf9Var = this.h;
        uf9Var.w.remove(this);
        c();
        uf9Var.r();
    }

    @Override // i07
    public final void e() {
        this.c = true;
        of9 of9Var = this.f;
        if (of9Var != null) {
            of9Var.a(this.g);
        }
    }

    @Override // i07
    public final void f(int i) {
        of9 of9Var = this.f;
        if (of9Var != null) {
            of9Var.c(this.g, i);
        } else {
            this.d = i;
            this.e = 0;
        }
    }

    @Override // i07
    public final void g() {
        h(0);
    }

    @Override // i07
    public final void h(int i) {
        this.c = false;
        of9 of9Var = this.f;
        if (of9Var != null) {
            int i2 = this.g;
            Bundle j = wx6.j(i, "unselectReason");
            int i3 = of9Var.d;
            of9Var.d = i3 + 1;
            of9Var.b(6, i3, i2, null, j);
        }
    }

    @Override // i07
    public final void i(int i) {
        of9 of9Var = this.f;
        if (of9Var != null) {
            of9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}

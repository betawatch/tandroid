// default package

import android.os.Bundle;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ai9 extends b27 implements wh9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public vh9 f;
    public int g;
    public final /* synthetic */ bi9 h;

    public ai9(bi9 bi9Var, String str, String str2) {
        this.h = bi9Var;
        this.a = str;
        this.b = str2;
    }

    @Override // wh9
    public final int a() {
        return this.g;
    }

    @Override // wh9
    public final void b(vh9 vh9Var) {
        this.f = vh9Var;
        int i = vh9Var.e;
        vh9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = vh9Var.d;
        vh9Var.d = i2 + 1;
        vh9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            vh9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                vh9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                vh9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override // wh9
    public final void c() {
        vh9 vh9Var = this.f;
        if (vh9Var != null) {
            int i = this.g;
            int i2 = vh9Var.d;
            vh9Var.d = i2 + 1;
            vh9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override // b27
    public final void d() {
        bi9 bi9Var = this.h;
        bi9Var.w.remove(this);
        c();
        bi9Var.r();
    }

    @Override // b27
    public final void e() {
        this.c = true;
        vh9 vh9Var = this.f;
        if (vh9Var != null) {
            vh9Var.a(this.g);
        }
    }

    @Override // b27
    public final void f(int i) {
        vh9 vh9Var = this.f;
        if (vh9Var != null) {
            vh9Var.c(this.g, i);
        } else {
            this.d = i;
            this.e = 0;
        }
    }

    @Override // b27
    public final void g() {
        h(0);
    }

    @Override // b27
    public final void h(int i) {
        this.c = false;
        vh9 vh9Var = this.f;
        if (vh9Var != null) {
            int i2 = this.g;
            Bundle j = a37.j(i, "unselectReason");
            int i3 = vh9Var.d;
            vh9Var.d = i3 + 1;
            vh9Var.b(6, i3, i2, null, j);
        }
    }

    @Override // b27
    public final void i(int i) {
        vh9 vh9Var = this.f;
        if (vh9Var != null) {
            vh9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}

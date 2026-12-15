// default package

import android.os.Bundle;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ei9 extends f27 implements ai9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public zh9 f;
    public int g;
    public final /* synthetic */ fi9 h;

    public ei9(fi9 fi9Var, String str, String str2) {
        this.h = fi9Var;
        this.a = str;
        this.b = str2;
    }

    @Override // ai9
    public final int a() {
        return this.g;
    }

    @Override // ai9
    public final void b(zh9 zh9Var) {
        this.f = zh9Var;
        int i = zh9Var.e;
        zh9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = zh9Var.d;
        zh9Var.d = i2 + 1;
        zh9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            zh9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                zh9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                zh9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override // ai9
    public final void c() {
        zh9 zh9Var = this.f;
        if (zh9Var != null) {
            int i = this.g;
            int i2 = zh9Var.d;
            zh9Var.d = i2 + 1;
            zh9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override // f27
    public final void d() {
        fi9 fi9Var = this.h;
        fi9Var.w.remove(this);
        c();
        fi9Var.r();
    }

    @Override // f27
    public final void e() {
        this.c = true;
        zh9 zh9Var = this.f;
        if (zh9Var != null) {
            zh9Var.a(this.g);
        }
    }

    @Override // f27
    public final void f(int i) {
        zh9 zh9Var = this.f;
        if (zh9Var != null) {
            zh9Var.c(this.g, i);
        } else {
            this.d = i;
            this.e = 0;
        }
    }

    @Override // f27
    public final void g() {
        h(0);
    }

    @Override // f27
    public final void h(int i) {
        this.c = false;
        zh9 zh9Var = this.f;
        if (zh9Var != null) {
            int i2 = this.g;
            Bundle j = e37.j(i, "unselectReason");
            int i3 = zh9Var.d;
            zh9Var.d = i3 + 1;
            zh9Var.b(6, i3, i2, null, j);
        }
    }

    @Override // f27
    public final void i(int i) {
        zh9 zh9Var = this.f;
        if (zh9Var != null) {
            zh9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}

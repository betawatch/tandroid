// default package

import android.os.Bundle;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class tc9 extends gy6 implements pc9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public oc9 f;
    public int g;
    public final /* synthetic */ uc9 h;

    public tc9(uc9 uc9Var, String str, String str2) {
        this.h = uc9Var;
        this.a = str;
        this.b = str2;
    }

    @Override // pc9
    public final int a() {
        return this.g;
    }

    @Override // pc9
    public final void b(oc9 oc9Var) {
        this.f = oc9Var;
        int i = oc9Var.e;
        oc9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = oc9Var.d;
        oc9Var.d = i2 + 1;
        oc9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            oc9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                oc9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                oc9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override // pc9
    public final void c() {
        oc9 oc9Var = this.f;
        if (oc9Var != null) {
            int i = this.g;
            int i2 = oc9Var.d;
            oc9Var.d = i2 + 1;
            oc9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override // gy6
    public final void d() {
        uc9 uc9Var = this.h;
        uc9Var.w.remove(this);
        c();
        uc9Var.r();
    }

    @Override // gy6
    public final void e() {
        this.c = true;
        oc9 oc9Var = this.f;
        if (oc9Var != null) {
            oc9Var.a(this.g);
        }
    }

    @Override // gy6
    public final void f(int i) {
        oc9 oc9Var = this.f;
        if (oc9Var != null) {
            oc9Var.c(this.g, i);
        } else {
            this.d = i;
            this.e = 0;
        }
    }

    @Override // gy6
    public final void g() {
        h(0);
    }

    @Override // gy6
    public final void h(int i) {
        this.c = false;
        oc9 oc9Var = this.f;
        if (oc9Var != null) {
            int i2 = this.g;
            Bundle j = uv6.j(i, "unselectReason");
            int i3 = oc9Var.d;
            oc9Var.d = i3 + 1;
            oc9Var.b(6, i3, i2, null, j);
        }
    }

    @Override // gy6
    public final void i(int i) {
        oc9 oc9Var = this.f;
        if (oc9Var != null) {
            oc9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}

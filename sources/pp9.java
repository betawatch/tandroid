// default package

import android.os.Bundle;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pp9 extends p87 implements lp9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public kp9 f;
    public int g;
    public final /* synthetic */ qp9 h;

    public pp9(qp9 qp9Var, String str, String str2) {
        this.h = qp9Var;
        this.a = str;
        this.b = str2;
    }

    @Override // lp9
    public final int a() {
        return this.g;
    }

    @Override // lp9
    public final void b(kp9 kp9Var) {
        this.f = kp9Var;
        int i = kp9Var.e;
        kp9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = kp9Var.d;
        kp9Var.d = i2 + 1;
        kp9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            kp9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                kp9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                kp9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override // lp9
    public final void c() {
        kp9 kp9Var = this.f;
        if (kp9Var != null) {
            int i = this.g;
            int i2 = kp9Var.d;
            kp9Var.d = i2 + 1;
            kp9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override // p87
    public final void d() {
        qp9 qp9Var = this.h;
        qp9Var.w.remove(this);
        c();
        qp9Var.r();
    }

    @Override // p87
    public final void e() {
        this.c = true;
        kp9 kp9Var = this.f;
        if (kp9Var != null) {
            kp9Var.a(this.g);
        }
    }

    @Override // p87
    public final void f(int i) {
        kp9 kp9Var = this.f;
        if (kp9Var != null) {
            kp9Var.c(this.g, i);
        } else {
            this.d = i;
            this.e = 0;
        }
    }

    @Override // p87
    public final void g() {
        h(0);
    }

    @Override // p87
    public final void h(int i) {
        this.c = false;
        kp9 kp9Var = this.f;
        if (kp9Var != null) {
            int i2 = this.g;
            Bundle i3 = dd9.i(i, "unselectReason");
            int i4 = kp9Var.d;
            kp9Var.d = i4 + 1;
            kp9Var.b(6, i4, i2, null, i3);
        }
    }

    @Override // p87
    public final void i(int i) {
        kp9 kp9Var = this.f;
        if (kp9Var != null) {
            kp9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}

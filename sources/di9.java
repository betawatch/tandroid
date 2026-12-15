// default package

import android.os.Bundle;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class di9 extends e27 implements zh9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public yh9 f;
    public int g;
    public final /* synthetic */ ei9 h;

    public di9(ei9 ei9Var, String str, String str2) {
        this.h = ei9Var;
        this.a = str;
        this.b = str2;
    }

    @Override // zh9
    public final int a() {
        return this.g;
    }

    @Override // zh9
    public final void b(yh9 yh9Var) {
        this.f = yh9Var;
        int i = yh9Var.e;
        yh9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = yh9Var.d;
        yh9Var.d = i2 + 1;
        yh9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            yh9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                yh9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                yh9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override // zh9
    public final void c() {
        yh9 yh9Var = this.f;
        if (yh9Var != null) {
            int i = this.g;
            int i2 = yh9Var.d;
            yh9Var.d = i2 + 1;
            yh9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override // e27
    public final void d() {
        ei9 ei9Var = this.h;
        ei9Var.w.remove(this);
        c();
        ei9Var.r();
    }

    @Override // e27
    public final void e() {
        this.c = true;
        yh9 yh9Var = this.f;
        if (yh9Var != null) {
            yh9Var.a(this.g);
        }
    }

    @Override // e27
    public final void f(int i) {
        yh9 yh9Var = this.f;
        if (yh9Var != null) {
            yh9Var.c(this.g, i);
        } else {
            this.d = i;
            this.e = 0;
        }
    }

    @Override // e27
    public final void g() {
        h(0);
    }

    @Override // e27
    public final void h(int i) {
        this.c = false;
        yh9 yh9Var = this.f;
        if (yh9Var != null) {
            int i2 = this.g;
            Bundle j = d37.j(i, "unselectReason");
            int i3 = yh9Var.d;
            yh9Var.d = i3 + 1;
            yh9Var.b(6, i3, i2, null, j);
        }
    }

    @Override // e27
    public final void i(int i) {
        yh9 yh9Var = this.f;
        if (yh9Var != null) {
            yh9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}

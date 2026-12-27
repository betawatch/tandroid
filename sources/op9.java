// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class op9 extends o87 implements lp9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public kp9 l;
    public final /* synthetic */ qp9 n;
    public int j = -1;
    public int m = -1;

    public op9(qp9 qp9Var, String str) {
        this.n = qp9Var;
        this.f = str;
    }

    @Override // lp9
    public final int a() {
        return this.m;
    }

    @Override // lp9
    public final void b(kp9 kp9Var) {
        np9 np9Var = new np9(this);
        this.l = kp9Var;
        int i = kp9Var.e;
        kp9Var.e = i + 1;
        int i2 = kp9Var.d;
        kp9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        kp9Var.b(11, i2, i, null, bundle);
        kp9Var.n.put(i2, np9Var);
        this.m = i;
        if (this.i) {
            kp9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                kp9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                kp9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override // lp9
    public final void c() {
        kp9 kp9Var = this.l;
        if (kp9Var != null) {
            int i = this.m;
            int i2 = kp9Var.d;
            kp9Var.d = i2 + 1;
            kp9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override // p87
    public final void d() {
        qp9 qp9Var = this.n;
        qp9Var.w.remove(this);
        c();
        qp9Var.r();
    }

    @Override // p87
    public final void e() {
        this.i = true;
        kp9 kp9Var = this.l;
        if (kp9Var != null) {
            kp9Var.a(this.m);
        }
    }

    @Override // p87
    public final void f(int i) {
        kp9 kp9Var = this.l;
        if (kp9Var != null) {
            kp9Var.c(this.m, i);
        } else {
            this.j = i;
            this.k = 0;
        }
    }

    @Override // p87
    public final void g() {
        h(0);
    }

    @Override // p87
    public final void h(int i) {
        this.i = false;
        kp9 kp9Var = this.l;
        if (kp9Var != null) {
            int i2 = this.m;
            Bundle i3 = dd9.i(i, "unselectReason");
            int i4 = kp9Var.d;
            kp9Var.d = i4 + 1;
            kp9Var.b(6, i4, i2, null, i3);
        }
    }

    @Override // p87
    public final void i(int i) {
        kp9 kp9Var = this.l;
        if (kp9Var != null) {
            kp9Var.d(this.m, i);
        } else {
            this.k += i;
        }
    }

    @Override // o87
    public final String j() {
        return this.g;
    }

    @Override // o87
    public final String k() {
        return this.h;
    }

    @Override // o87
    public final void m(String str) {
        kp9 kp9Var = this.l;
        if (kp9Var != null) {
            int i = this.m;
            kp9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = kp9Var.d;
            kp9Var.d = i2 + 1;
            kp9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override // o87
    public final void n(String str) {
        kp9 kp9Var = this.l;
        if (kp9Var != null) {
            int i = this.m;
            kp9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = kp9Var.d;
            kp9Var.d = i2 + 1;
            kp9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override // o87
    public final void o(List list) {
        kp9 kp9Var = this.l;
        if (kp9Var != null) {
            int i = this.m;
            kp9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = kp9Var.d;
            kp9Var.d = i2 + 1;
            kp9Var.b(14, i2, i, null, bundle);
        }
    }
}

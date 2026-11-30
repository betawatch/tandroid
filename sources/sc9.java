// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sc9 extends fy6 implements pc9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public oc9 l;
    public final /* synthetic */ uc9 n;
    public int j = -1;
    public int m = -1;

    public sc9(uc9 uc9Var, String str) {
        this.n = uc9Var;
        this.f = str;
    }

    @Override // pc9
    public final int a() {
        return this.m;
    }

    @Override // pc9
    public final void b(oc9 oc9Var) {
        rc9 rc9Var = new rc9(this);
        this.l = oc9Var;
        int i = oc9Var.e;
        oc9Var.e = i + 1;
        int i2 = oc9Var.d;
        oc9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        oc9Var.b(11, i2, i, null, bundle);
        oc9Var.n.put(i2, rc9Var);
        this.m = i;
        if (this.i) {
            oc9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                oc9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                oc9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override // pc9
    public final void c() {
        oc9 oc9Var = this.l;
        if (oc9Var != null) {
            int i = this.m;
            int i2 = oc9Var.d;
            oc9Var.d = i2 + 1;
            oc9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override // gy6
    public final void d() {
        uc9 uc9Var = this.n;
        uc9Var.w.remove(this);
        c();
        uc9Var.r();
    }

    @Override // gy6
    public final void e() {
        this.i = true;
        oc9 oc9Var = this.l;
        if (oc9Var != null) {
            oc9Var.a(this.m);
        }
    }

    @Override // gy6
    public final void f(int i) {
        oc9 oc9Var = this.l;
        if (oc9Var != null) {
            oc9Var.c(this.m, i);
        } else {
            this.j = i;
            this.k = 0;
        }
    }

    @Override // gy6
    public final void g() {
        h(0);
    }

    @Override // gy6
    public final void h(int i) {
        this.i = false;
        oc9 oc9Var = this.l;
        if (oc9Var != null) {
            int i2 = this.m;
            Bundle j = uv6.j(i, "unselectReason");
            int i3 = oc9Var.d;
            oc9Var.d = i3 + 1;
            oc9Var.b(6, i3, i2, null, j);
        }
    }

    @Override // gy6
    public final void i(int i) {
        oc9 oc9Var = this.l;
        if (oc9Var != null) {
            oc9Var.d(this.m, i);
        } else {
            this.k += i;
        }
    }

    @Override // fy6
    public final String j() {
        return this.g;
    }

    @Override // fy6
    public final String k() {
        return this.h;
    }

    @Override // fy6
    public final void m(String str) {
        oc9 oc9Var = this.l;
        if (oc9Var != null) {
            int i = this.m;
            oc9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = oc9Var.d;
            oc9Var.d = i2 + 1;
            oc9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override // fy6
    public final void n(String str) {
        oc9 oc9Var = this.l;
        if (oc9Var != null) {
            int i = this.m;
            oc9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = oc9Var.d;
            oc9Var.d = i2 + 1;
            oc9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override // fy6
    public final void o(List list) {
        oc9 oc9Var = this.l;
        if (oc9Var != null) {
            int i = this.m;
            oc9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = oc9Var.d;
            oc9Var.d = i2 + 1;
            oc9Var.b(14, i2, i, null, bundle);
        }
    }
}

// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ak9 extends j37 implements xj9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public wj9 l;
    public final /* synthetic */ ck9 n;
    public int j = -1;
    public int m = -1;

    public ak9(ck9 ck9Var, String str) {
        this.n = ck9Var;
        this.f = str;
    }

    @Override // xj9
    public final int a() {
        return this.m;
    }

    @Override // xj9
    public final void b(wj9 wj9Var) {
        zj9 zj9Var = new zj9(this);
        this.l = wj9Var;
        int i = wj9Var.e;
        wj9Var.e = i + 1;
        int i2 = wj9Var.d;
        wj9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        wj9Var.b(11, i2, i, null, bundle);
        wj9Var.n.put(i2, zj9Var);
        this.m = i;
        if (this.i) {
            wj9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                wj9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                wj9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override // xj9
    public final void c() {
        wj9 wj9Var = this.l;
        if (wj9Var != null) {
            int i = this.m;
            int i2 = wj9Var.d;
            wj9Var.d = i2 + 1;
            wj9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override // k37
    public final void d() {
        ck9 ck9Var = this.n;
        ck9Var.w.remove(this);
        c();
        ck9Var.r();
    }

    @Override // k37
    public final void e() {
        this.i = true;
        wj9 wj9Var = this.l;
        if (wj9Var != null) {
            wj9Var.a(this.m);
        }
    }

    @Override // k37
    public final void f(int i) {
        wj9 wj9Var = this.l;
        if (wj9Var != null) {
            wj9Var.c(this.m, i);
        } else {
            this.j = i;
            this.k = 0;
        }
    }

    @Override // k37
    public final void g() {
        h(0);
    }

    @Override // k37
    public final void h(int i) {
        this.i = false;
        wj9 wj9Var = this.l;
        if (wj9Var != null) {
            int i2 = this.m;
            Bundle j = j47.j(i, "unselectReason");
            int i3 = wj9Var.d;
            wj9Var.d = i3 + 1;
            wj9Var.b(6, i3, i2, null, j);
        }
    }

    @Override // k37
    public final void i(int i) {
        wj9 wj9Var = this.l;
        if (wj9Var != null) {
            wj9Var.d(this.m, i);
        } else {
            this.k += i;
        }
    }

    @Override // j37
    public final String j() {
        return this.g;
    }

    @Override // j37
    public final String k() {
        return this.h;
    }

    @Override // j37
    public final void m(String str) {
        wj9 wj9Var = this.l;
        if (wj9Var != null) {
            int i = this.m;
            wj9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = wj9Var.d;
            wj9Var.d = i2 + 1;
            wj9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override // j37
    public final void n(String str) {
        wj9 wj9Var = this.l;
        if (wj9Var != null) {
            int i = this.m;
            wj9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = wj9Var.d;
            wj9Var.d = i2 + 1;
            wj9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override // j37
    public final void o(List list) {
        wj9 wj9Var = this.l;
        if (wj9Var != null) {
            int i = this.m;
            wj9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = wj9Var.d;
            wj9Var.d = i2 + 1;
            wj9Var.b(14, i2, i, null, bundle);
        }
    }
}

// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ap9 extends y77 implements xo9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public wo9 l;
    public final /* synthetic */ cp9 n;
    public int j = -1;
    public int m = -1;

    public ap9(cp9 cp9Var, String str) {
        this.n = cp9Var;
        this.f = str;
    }

    @Override // xo9
    public final int a() {
        return this.m;
    }

    @Override // xo9
    public final void b(wo9 wo9Var) {
        zo9 zo9Var = new zo9(this);
        this.l = wo9Var;
        int i = wo9Var.e;
        wo9Var.e = i + 1;
        int i2 = wo9Var.d;
        wo9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        wo9Var.b(11, i2, i, null, bundle);
        wo9Var.n.put(i2, zo9Var);
        this.m = i;
        if (this.i) {
            wo9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                wo9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                wo9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override // xo9
    public final void c() {
        wo9 wo9Var = this.l;
        if (wo9Var != null) {
            int i = this.m;
            int i2 = wo9Var.d;
            wo9Var.d = i2 + 1;
            wo9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override // z77
    public final void d() {
        cp9 cp9Var = this.n;
        cp9Var.w.remove(this);
        c();
        cp9Var.r();
    }

    @Override // z77
    public final void e() {
        this.i = true;
        wo9 wo9Var = this.l;
        if (wo9Var != null) {
            wo9Var.a(this.m);
        }
    }

    @Override // z77
    public final void f(int i) {
        wo9 wo9Var = this.l;
        if (wo9Var != null) {
            wo9Var.c(this.m, i);
        } else {
            this.j = i;
            this.k = 0;
        }
    }

    @Override // z77
    public final void g() {
        h(0);
    }

    @Override // z77
    public final void h(int i) {
        this.i = false;
        wo9 wo9Var = this.l;
        if (wo9Var != null) {
            int i2 = this.m;
            Bundle j = le9.j(i, "unselectReason");
            int i3 = wo9Var.d;
            wo9Var.d = i3 + 1;
            wo9Var.b(6, i3, i2, null, j);
        }
    }

    @Override // z77
    public final void i(int i) {
        wo9 wo9Var = this.l;
        if (wo9Var != null) {
            wo9Var.d(this.m, i);
        } else {
            this.k += i;
        }
    }

    @Override // y77
    public final String j() {
        return this.g;
    }

    @Override // y77
    public final String k() {
        return this.h;
    }

    @Override // y77
    public final void m(String str) {
        wo9 wo9Var = this.l;
        if (wo9Var != null) {
            int i = this.m;
            wo9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = wo9Var.d;
            wo9Var.d = i2 + 1;
            wo9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override // y77
    public final void n(String str) {
        wo9 wo9Var = this.l;
        if (wo9Var != null) {
            int i = this.m;
            wo9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = wo9Var.d;
            wo9Var.d = i2 + 1;
            wo9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override // y77
    public final void o(List list) {
        wo9 wo9Var = this.l;
        if (wo9Var != null) {
            int i = this.m;
            wo9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = wo9Var.d;
            wo9Var.d = i2 + 1;
            wo9Var.b(14, i2, i, null, bundle);
        }
    }
}

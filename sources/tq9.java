// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class tq9 extends j97 implements qq9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public pq9 l;
    public final /* synthetic */ vq9 n;
    public int j = -1;
    public int m = -1;

    public tq9(vq9 vq9Var, String str) {
        this.n = vq9Var;
        this.f = str;
    }

    @Override // qq9
    public final int a() {
        return this.m;
    }

    @Override // qq9
    public final void b(pq9 pq9Var) {
        sq9 sq9Var = new sq9(this);
        this.l = pq9Var;
        int i = pq9Var.e;
        pq9Var.e = i + 1;
        int i2 = pq9Var.d;
        pq9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        pq9Var.b(11, i2, i, null, bundle);
        pq9Var.n.put(i2, sq9Var);
        this.m = i;
        if (this.i) {
            pq9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                pq9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                pq9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override // qq9
    public final void c() {
        pq9 pq9Var = this.l;
        if (pq9Var != null) {
            int i = this.m;
            int i2 = pq9Var.d;
            pq9Var.d = i2 + 1;
            pq9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override // k97
    public final void d() {
        vq9 vq9Var = this.n;
        vq9Var.w.remove(this);
        c();
        vq9Var.r();
    }

    @Override // k97
    public final void e() {
        this.i = true;
        pq9 pq9Var = this.l;
        if (pq9Var != null) {
            pq9Var.a(this.m);
        }
    }

    @Override // k97
    public final void f(int i) {
        pq9 pq9Var = this.l;
        if (pq9Var != null) {
            pq9Var.c(this.m, i);
        } else {
            this.j = i;
            this.k = 0;
        }
    }

    @Override // k97
    public final void g() {
        h(0);
    }

    @Override // k97
    public final void h(int i) {
        this.i = false;
        pq9 pq9Var = this.l;
        if (pq9Var != null) {
            int i2 = this.m;
            Bundle i3 = dg9.i(i, "unselectReason");
            int i4 = pq9Var.d;
            pq9Var.d = i4 + 1;
            pq9Var.b(6, i4, i2, null, i3);
        }
    }

    @Override // k97
    public final void i(int i) {
        pq9 pq9Var = this.l;
        if (pq9Var != null) {
            pq9Var.d(this.m, i);
        } else {
            this.k += i;
        }
    }

    @Override // j97
    public final String j() {
        return this.g;
    }

    @Override // j97
    public final String k() {
        return this.h;
    }

    @Override // j97
    public final void m(String str) {
        pq9 pq9Var = this.l;
        if (pq9Var != null) {
            int i = this.m;
            pq9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = pq9Var.d;
            pq9Var.d = i2 + 1;
            pq9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override // j97
    public final void n(String str) {
        pq9 pq9Var = this.l;
        if (pq9Var != null) {
            int i = this.m;
            pq9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = pq9Var.d;
            pq9Var.d = i2 + 1;
            pq9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override // j97
    public final void o(List list) {
        pq9 pq9Var = this.l;
        if (pq9Var != null) {
            int i = this.m;
            pq9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = pq9Var.d;
            pq9Var.d = i2 + 1;
            pq9Var.b(14, i2, i, null, bundle);
        }
    }
}

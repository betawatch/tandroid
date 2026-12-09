// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gh9 extends s17 implements dh9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public ch9 l;
    public final /* synthetic */ ih9 n;
    public int j = -1;
    public int m = -1;

    public gh9(ih9 ih9Var, String str) {
        this.n = ih9Var;
        this.f = str;
    }

    @Override // dh9
    public final int a() {
        return this.m;
    }

    @Override // dh9
    public final void b(ch9 ch9Var) {
        fh9 fh9Var = new fh9(this);
        this.l = ch9Var;
        int i = ch9Var.e;
        ch9Var.e = i + 1;
        int i2 = ch9Var.d;
        ch9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        ch9Var.b(11, i2, i, null, bundle);
        ch9Var.n.put(i2, fh9Var);
        this.m = i;
        if (this.i) {
            ch9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                ch9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                ch9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override // dh9
    public final void c() {
        ch9 ch9Var = this.l;
        if (ch9Var != null) {
            int i = this.m;
            int i2 = ch9Var.d;
            ch9Var.d = i2 + 1;
            ch9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override // t17
    public final void d() {
        ih9 ih9Var = this.n;
        ih9Var.w.remove(this);
        c();
        ih9Var.r();
    }

    @Override // t17
    public final void e() {
        this.i = true;
        ch9 ch9Var = this.l;
        if (ch9Var != null) {
            ch9Var.a(this.m);
        }
    }

    @Override // t17
    public final void f(int i) {
        ch9 ch9Var = this.l;
        if (ch9Var != null) {
            ch9Var.c(this.m, i);
        } else {
            this.j = i;
            this.k = 0;
        }
    }

    @Override // t17
    public final void g() {
        h(0);
    }

    @Override // t17
    public final void h(int i) {
        this.i = false;
        ch9 ch9Var = this.l;
        if (ch9Var != null) {
            int i2 = this.m;
            Bundle j = j07.j(i, "unselectReason");
            int i3 = ch9Var.d;
            ch9Var.d = i3 + 1;
            ch9Var.b(6, i3, i2, null, j);
        }
    }

    @Override // t17
    public final void i(int i) {
        ch9 ch9Var = this.l;
        if (ch9Var != null) {
            ch9Var.d(this.m, i);
        } else {
            this.k += i;
        }
    }

    @Override // s17
    public final String j() {
        return this.g;
    }

    @Override // s17
    public final String k() {
        return this.h;
    }

    @Override // s17
    public final void m(String str) {
        ch9 ch9Var = this.l;
        if (ch9Var != null) {
            int i = this.m;
            ch9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = ch9Var.d;
            ch9Var.d = i2 + 1;
            ch9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override // s17
    public final void n(String str) {
        ch9 ch9Var = this.l;
        if (ch9Var != null) {
            int i = this.m;
            ch9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = ch9Var.d;
            ch9Var.d = i2 + 1;
            ch9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override // s17
    public final void o(List list) {
        ch9 ch9Var = this.l;
        if (ch9Var != null) {
            int i = this.m;
            ch9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = ch9Var.d;
            ch9Var.d = i2 + 1;
            ch9Var.b(14, i2, i, null, bundle);
        }
    }
}

// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ov9 extends yth {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ rv9 j;

    public ov9(rv9 rv9Var, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = rv9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = arrayList;
        this.g = i6;
        this.h = i7;
        this.i = arrayList2;
    }

    @Override // yth
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // yth
    public final boolean b(int i, int i2) {
        n57 n57Var;
        rv9 rv9Var = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i == this.b && i2 == rv9Var.s) {
                return true;
            }
            if (i == this.c && i2 == rv9Var.y) {
                return true;
            }
        }
        n57 n57Var2 = null;
        int i3 = this.d;
        if (i < i3 || i >= this.e) {
            int i4 = this.g;
            n57Var = (i < i4 || i >= this.h) ? null : (n57) this.i.get(i - i4);
        } else {
            n57Var = (n57) this.f.get(i - i3);
        }
        int i5 = rv9Var.w;
        if (i2 < i5 || i2 >= rv9Var.x) {
            int i6 = rv9Var.H;
            if (i2 >= i6 && i2 < rv9Var.I) {
                n57Var2 = (n57) rv9Var.f.get(i2 - i6);
            }
        } else {
            n57Var2 = (n57) rv9Var.e.get(i2 - i5);
        }
        return (n57Var2 == null || n57Var == null || n57Var2.I0() == null || n57Var.I0() == null || n57Var2.I0().id != n57Var.I0().id) ? false : true;
    }

    @Override // yth
    public final int c() {
        return this.j.r;
    }

    @Override // yth
    public final int d() {
        return this.a;
    }
}

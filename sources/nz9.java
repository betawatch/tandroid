// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nz9 extends lne {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ rz9 j;

    public nz9(rz9 rz9Var, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = rz9Var;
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

    @Override // lne
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // lne
    public final boolean b(int i, int i2) {
        a77 a77Var;
        rz9 rz9Var = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i == this.b && i2 == rz9Var.s) {
                return true;
            }
            if (i == this.c && i2 == rz9Var.y) {
                return true;
            }
        }
        a77 a77Var2 = null;
        int i3 = this.d;
        if (i < i3 || i >= this.e) {
            int i4 = this.g;
            a77Var = (i < i4 || i >= this.h) ? null : (a77) this.i.get(i - i4);
        } else {
            a77Var = (a77) this.f.get(i - i3);
        }
        int i5 = rz9Var.w;
        if (i2 < i5 || i2 >= rz9Var.x) {
            int i6 = rz9Var.E;
            if (i2 >= i6 && i2 < rz9Var.F) {
                a77Var2 = (a77) rz9Var.f.get(i2 - i6);
            }
        } else {
            a77Var2 = (a77) rz9Var.e.get(i2 - i5);
        }
        return (a77Var2 == null || a77Var == null || a77Var2.F0() == null || a77Var.F0() == null || a77Var2.F0().id != a77Var.F0().id) ? false : true;
    }

    @Override // lne
    public final int c() {
        return this.j.r;
    }

    @Override // lne
    public final int d() {
        return this.a;
    }
}

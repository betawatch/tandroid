// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gy9 extends nle {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ ky9 j;

    public gy9(ky9 ky9Var, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = ky9Var;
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

    @Override // nle
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // nle
    public final boolean b(int i, int i2) {
        y57 y57Var;
        ky9 ky9Var = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i == this.b && i2 == ky9Var.s) {
                return true;
            }
            if (i == this.c && i2 == ky9Var.y) {
                return true;
            }
        }
        y57 y57Var2 = null;
        int i3 = this.d;
        if (i < i3 || i >= this.e) {
            int i4 = this.g;
            y57Var = (i < i4 || i >= this.h) ? null : (y57) this.i.get(i - i4);
        } else {
            y57Var = (y57) this.f.get(i - i3);
        }
        int i5 = ky9Var.w;
        if (i2 < i5 || i2 >= ky9Var.x) {
            int i6 = ky9Var.E;
            if (i2 >= i6 && i2 < ky9Var.F) {
                y57Var2 = (y57) ky9Var.f.get(i2 - i6);
            }
        } else {
            y57Var2 = (y57) ky9Var.e.get(i2 - i5);
        }
        return (y57Var2 == null || y57Var == null || y57Var2.F0() == null || y57Var.F0() == null || y57Var2.F0().id != y57Var.F0().id) ? false : true;
    }

    @Override // nle
    public final int c() {
        return this.j.r;
    }

    @Override // nle
    public final int d() {
        return this.a;
    }
}

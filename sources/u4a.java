// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class u4a extends due {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ y4a j;

    public u4a(y4a y4aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = y4aVar;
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

    @Override // due
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // due
    public final boolean b(int i, int i2) {
        bb7 bb7Var;
        y4a y4aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i == this.b && i2 == y4aVar.s) {
                return true;
            }
            if (i == this.c && i2 == y4aVar.y) {
                return true;
            }
        }
        bb7 bb7Var2 = null;
        int i3 = this.d;
        if (i < i3 || i >= this.e) {
            int i4 = this.g;
            bb7Var = (i < i4 || i >= this.h) ? null : (bb7) this.i.get(i - i4);
        } else {
            bb7Var = (bb7) this.f.get(i - i3);
        }
        int i5 = y4aVar.w;
        if (i2 < i5 || i2 >= y4aVar.x) {
            int i6 = y4aVar.E;
            if (i2 >= i6 && i2 < y4aVar.F) {
                bb7Var2 = (bb7) y4aVar.f.get(i2 - i6);
            }
        } else {
            bb7Var2 = (bb7) y4aVar.e.get(i2 - i5);
        }
        return (bb7Var2 == null || bb7Var == null || bb7Var2.F0() == null || bb7Var.F0() == null || bb7Var2.F0().id != bb7Var.F0().id) ? false : true;
    }

    @Override // due
    public final int c() {
        return this.j.r;
    }

    @Override // due
    public final int d() {
        return this.a;
    }
}

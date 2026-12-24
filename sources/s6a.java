// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class s6a extends hxe {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ w6a j;

    public s6a(w6a w6aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = w6aVar;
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

    @Override // hxe
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // hxe
    public final boolean b(int i, int i2) {
        fc7 fc7Var;
        w6a w6aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i == this.b && i2 == w6aVar.s) {
                return true;
            }
            if (i == this.c && i2 == w6aVar.y) {
                return true;
            }
        }
        fc7 fc7Var2 = null;
        int i3 = this.d;
        if (i < i3 || i >= this.e) {
            int i4 = this.g;
            fc7Var = (i < i4 || i >= this.h) ? null : (fc7) this.i.get(i - i4);
        } else {
            fc7Var = (fc7) this.f.get(i - i3);
        }
        int i5 = w6aVar.w;
        if (i2 < i5 || i2 >= w6aVar.x) {
            int i6 = w6aVar.E;
            if (i2 >= i6 && i2 < w6aVar.F) {
                fc7Var2 = (fc7) w6aVar.f.get(i2 - i6);
            }
        } else {
            fc7Var2 = (fc7) w6aVar.e.get(i2 - i5);
        }
        return (fc7Var2 == null || fc7Var == null || fc7Var2.I0() == null || fc7Var.I0() == null || fc7Var2.I0().id != fc7Var.I0().id) ? false : true;
    }

    @Override // hxe
    public final int c() {
        return this.j.r;
    }

    @Override // hxe
    public final int d() {
        return this.a;
    }
}

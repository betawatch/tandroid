// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class l3a extends xre {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ p3a j;

    public l3a(p3a p3aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = p3aVar;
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

    @Override // xre
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // xre
    public final boolean b(int i, int i2) {
        ca7 ca7Var;
        p3a p3aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i == this.b && i2 == p3aVar.s) {
                return true;
            }
            if (i == this.c && i2 == p3aVar.y) {
                return true;
            }
        }
        ca7 ca7Var2 = null;
        int i3 = this.d;
        if (i < i3 || i >= this.e) {
            int i4 = this.g;
            ca7Var = (i < i4 || i >= this.h) ? null : (ca7) this.i.get(i - i4);
        } else {
            ca7Var = (ca7) this.f.get(i - i3);
        }
        int i5 = p3aVar.w;
        if (i2 < i5 || i2 >= p3aVar.x) {
            int i6 = p3aVar.E;
            if (i2 >= i6 && i2 < p3aVar.F) {
                ca7Var2 = (ca7) p3aVar.f.get(i2 - i6);
            }
        } else {
            ca7Var2 = (ca7) p3aVar.e.get(i2 - i5);
        }
        return (ca7Var2 == null || ca7Var == null || ca7Var2.F0() == null || ca7Var.F0() == null || ca7Var2.F0().id != ca7Var.F0().id) ? false : true;
    }

    @Override // xre
    public final int c() {
        return this.j.r;
    }

    @Override // xre
    public final int d() {
        return this.a;
    }
}

// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class q4a extends rte {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ u4a j;

    public q4a(u4a u4aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = u4aVar;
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

    @Override // rte
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // rte
    public final boolean b(int i, int i2) {
        xa7 xa7Var;
        u4a u4aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i == this.b && i2 == u4aVar.s) {
                return true;
            }
            if (i == this.c && i2 == u4aVar.y) {
                return true;
            }
        }
        xa7 xa7Var2 = null;
        int i3 = this.d;
        if (i < i3 || i >= this.e) {
            int i4 = this.g;
            xa7Var = (i < i4 || i >= this.h) ? null : (xa7) this.i.get(i - i4);
        } else {
            xa7Var = (xa7) this.f.get(i - i3);
        }
        int i5 = u4aVar.w;
        if (i2 < i5 || i2 >= u4aVar.x) {
            int i6 = u4aVar.E;
            if (i2 >= i6 && i2 < u4aVar.F) {
                xa7Var2 = (xa7) u4aVar.f.get(i2 - i6);
            }
        } else {
            xa7Var2 = (xa7) u4aVar.e.get(i2 - i5);
        }
        return (xa7Var2 == null || xa7Var == null || xa7Var2.F0() == null || xa7Var.F0() == null || xa7Var2.F0().id != xa7Var.F0().id) ? false : true;
    }

    @Override // rte
    public final int c() {
        return this.j.r;
    }

    @Override // rte
    public final int d() {
        return this.a;
    }
}

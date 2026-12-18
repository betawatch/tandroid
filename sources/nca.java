// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nca extends x4f {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ rca j;

    public nca(rca rcaVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = rcaVar;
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

    @Override // x4f
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // x4f
    public final boolean b(int i, int i2) {
        ug7 ug7Var;
        rca rcaVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i == this.b && i2 == rcaVar.s) {
                return true;
            }
            if (i == this.c && i2 == rcaVar.y) {
                return true;
            }
        }
        ug7 ug7Var2 = null;
        int i3 = this.d;
        if (i < i3 || i >= this.e) {
            int i4 = this.g;
            ug7Var = (i < i4 || i >= this.h) ? null : (ug7) this.i.get(i - i4);
        } else {
            ug7Var = (ug7) this.f.get(i - i3);
        }
        int i5 = rcaVar.w;
        if (i2 < i5 || i2 >= rcaVar.x) {
            int i6 = rcaVar.H;
            if (i2 >= i6 && i2 < rcaVar.I) {
                ug7Var2 = (ug7) rcaVar.f.get(i2 - i6);
            }
        } else {
            ug7Var2 = (ug7) rcaVar.e.get(i2 - i5);
        }
        return (ug7Var2 == null || ug7Var == null || ug7Var2.F0() == null || ug7Var.F0() == null || ug7Var2.F0().id != ug7Var.F0().id) ? false : true;
    }

    @Override // x4f
    public final int c() {
        return this.j.r;
    }

    @Override // x4f
    public final int d() {
        return this.a;
    }
}

// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class g1a extends rpe {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ k1a j;

    public g1a(k1a k1aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = k1aVar;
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

    @Override // rpe
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // rpe
    public final boolean b(int i, int i2) {
        s87 s87Var;
        k1a k1aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i == this.b && i2 == k1aVar.s) {
                return true;
            }
            if (i == this.c && i2 == k1aVar.y) {
                return true;
            }
        }
        s87 s87Var2 = null;
        int i3 = this.d;
        if (i < i3 || i >= this.e) {
            int i4 = this.g;
            s87Var = (i < i4 || i >= this.h) ? null : (s87) this.i.get(i - i4);
        } else {
            s87Var = (s87) this.f.get(i - i3);
        }
        int i5 = k1aVar.w;
        if (i2 < i5 || i2 >= k1aVar.x) {
            int i6 = k1aVar.E;
            if (i2 >= i6 && i2 < k1aVar.F) {
                s87Var2 = (s87) k1aVar.f.get(i2 - i6);
            }
        } else {
            s87Var2 = (s87) k1aVar.e.get(i2 - i5);
        }
        return (s87Var2 == null || s87Var == null || s87Var2.F0() == null || s87Var.F0() == null || s87Var2.F0().id != s87Var.F0().id) ? false : true;
    }

    @Override // rpe
    public final int c() {
        return this.j.r;
    }

    @Override // rpe
    public final int d() {
        return this.a;
    }
}

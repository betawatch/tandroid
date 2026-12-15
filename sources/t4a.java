// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class t4a extends bue {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ x4a j;

    public t4a(x4a x4aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = x4aVar;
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

    @Override // bue
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // bue
    public final boolean b(int i, int i2) {
        ab7 ab7Var;
        x4a x4aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i == this.b && i2 == x4aVar.s) {
                return true;
            }
            if (i == this.c && i2 == x4aVar.y) {
                return true;
            }
        }
        ab7 ab7Var2 = null;
        int i3 = this.d;
        if (i < i3 || i >= this.e) {
            int i4 = this.g;
            ab7Var = (i < i4 || i >= this.h) ? null : (ab7) this.i.get(i - i4);
        } else {
            ab7Var = (ab7) this.f.get(i - i3);
        }
        int i5 = x4aVar.w;
        if (i2 < i5 || i2 >= x4aVar.x) {
            int i6 = x4aVar.E;
            if (i2 >= i6 && i2 < x4aVar.F) {
                ab7Var2 = (ab7) x4aVar.f.get(i2 - i6);
            }
        } else {
            ab7Var2 = (ab7) x4aVar.e.get(i2 - i5);
        }
        return (ab7Var2 == null || ab7Var == null || ab7Var2.F0() == null || ab7Var.F0() == null || ab7Var2.F0().id != ab7Var.F0().id) ? false : true;
    }

    @Override // bue
    public final int c() {
        return this.j.r;
    }

    @Override // bue
    public final int d() {
        return this.a;
    }
}

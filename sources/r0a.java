// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class r0a extends toe {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ v0a j;

    public r0a(v0a v0aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = v0aVar;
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

    @Override // toe
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // toe
    public final boolean b(int i, int i2) {
        z77 z77Var;
        v0a v0aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i == this.b && i2 == v0aVar.s) {
                return true;
            }
            if (i == this.c && i2 == v0aVar.y) {
                return true;
            }
        }
        z77 z77Var2 = null;
        int i3 = this.d;
        if (i < i3 || i >= this.e) {
            int i4 = this.g;
            z77Var = (i < i4 || i >= this.h) ? null : (z77) this.i.get(i - i4);
        } else {
            z77Var = (z77) this.f.get(i - i3);
        }
        int i5 = v0aVar.w;
        if (i2 < i5 || i2 >= v0aVar.x) {
            int i6 = v0aVar.E;
            if (i2 >= i6 && i2 < v0aVar.F) {
                z77Var2 = (z77) v0aVar.f.get(i2 - i6);
            }
        } else {
            z77Var2 = (z77) v0aVar.e.get(i2 - i5);
        }
        return (z77Var2 == null || z77Var == null || z77Var2.F0() == null || z77Var.F0() == null || z77Var2.F0().id != z77Var.F0().id) ? false : true;
    }

    @Override // toe
    public final int c() {
        return this.j.r;
    }

    @Override // toe
    public final int d() {
        return this.a;
    }
}

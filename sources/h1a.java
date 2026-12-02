// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class h1a extends spe {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ l1a j;

    public h1a(l1a l1aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = l1aVar;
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

    @Override // spe
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // spe
    public final boolean b(int i, int i2) {
        t87 t87Var;
        l1a l1aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i == this.b && i2 == l1aVar.s) {
                return true;
            }
            if (i == this.c && i2 == l1aVar.y) {
                return true;
            }
        }
        t87 t87Var2 = null;
        int i3 = this.d;
        if (i < i3 || i >= this.e) {
            int i4 = this.g;
            t87Var = (i < i4 || i >= this.h) ? null : (t87) this.i.get(i - i4);
        } else {
            t87Var = (t87) this.f.get(i - i3);
        }
        int i5 = l1aVar.w;
        if (i2 < i5 || i2 >= l1aVar.x) {
            int i6 = l1aVar.E;
            if (i2 >= i6 && i2 < l1aVar.F) {
                t87Var2 = (t87) l1aVar.f.get(i2 - i6);
            }
        } else {
            t87Var2 = (t87) l1aVar.e.get(i2 - i5);
        }
        return (t87Var2 == null || t87Var == null || t87Var2.F0() == null || t87Var.F0() == null || t87Var2.F0().id != t87Var.F0().id) ? false : true;
    }

    @Override // spe
    public final int c() {
        return this.j.r;
    }

    @Override // spe
    public final int d() {
        return this.a;
    }
}

// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class a4a extends uhh {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ e4a j;

    public a4a(e4a e4aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = e4aVar;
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

    @Override // uhh
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // uhh
    public final boolean b(int i, int i2) {
        xa7 xa7Var;
        e4a e4aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i == this.b && i2 == e4aVar.s) {
                return true;
            }
            if (i == this.c && i2 == e4aVar.y) {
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
        int i5 = e4aVar.w;
        if (i2 < i5 || i2 >= e4aVar.x) {
            int i6 = e4aVar.H;
            if (i2 >= i6 && i2 < e4aVar.I) {
                xa7Var2 = (xa7) e4aVar.f.get(i2 - i6);
            }
        } else {
            xa7Var2 = (xa7) e4aVar.e.get(i2 - i5);
        }
        return (xa7Var2 == null || xa7Var == null || xa7Var2.I0() == null || xa7Var.I0() == null || xa7Var2.I0().id != xa7Var.I0().id) ? false : true;
    }

    @Override // uhh
    public final int c() {
        return this.j.r;
    }

    @Override // uhh
    public final int d() {
        return this.a;
    }
}

// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class uda extends uqg {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ yda j;

    public uda(yda ydaVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = ydaVar;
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

    @Override // uqg
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // uqg
    public final boolean b(int i, int i2) {
        vh7 vh7Var;
        yda ydaVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i == this.b && i2 == ydaVar.s) {
                return true;
            }
            if (i == this.c && i2 == ydaVar.y) {
                return true;
            }
        }
        vh7 vh7Var2 = null;
        int i3 = this.d;
        if (i < i3 || i >= this.e) {
            int i4 = this.g;
            vh7Var = (i < i4 || i >= this.h) ? null : (vh7) this.i.get(i - i4);
        } else {
            vh7Var = (vh7) this.f.get(i - i3);
        }
        int i5 = ydaVar.w;
        if (i2 < i5 || i2 >= ydaVar.x) {
            int i6 = ydaVar.H;
            if (i2 >= i6 && i2 < ydaVar.I) {
                vh7Var2 = (vh7) ydaVar.f.get(i2 - i6);
            }
        } else {
            vh7Var2 = (vh7) ydaVar.e.get(i2 - i5);
        }
        return (vh7Var2 == null || vh7Var == null || vh7Var2.I0() == null || vh7Var.I0() == null || vh7Var2.I0().id != vh7Var.I0().id) ? false : true;
    }

    @Override // uqg
    public final int c() {
        return this.j.r;
    }

    @Override // uqg
    public final int d() {
        return this.a;
    }
}

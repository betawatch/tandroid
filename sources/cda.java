// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class cda extends f6f {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ gda j;

    public cda(gda gdaVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = gdaVar;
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

    @Override // f6f
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // f6f
    public final boolean b(int i, int i2) {
        qh7 qh7Var;
        gda gdaVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i == this.b && i2 == gdaVar.s) {
                return true;
            }
            if (i == this.c && i2 == gdaVar.y) {
                return true;
            }
        }
        qh7 qh7Var2 = null;
        int i3 = this.d;
        if (i < i3 || i >= this.e) {
            int i4 = this.g;
            qh7Var = (i < i4 || i >= this.h) ? null : (qh7) this.i.get(i - i4);
        } else {
            qh7Var = (qh7) this.f.get(i - i3);
        }
        int i5 = gdaVar.w;
        if (i2 < i5 || i2 >= gdaVar.x) {
            int i6 = gdaVar.H;
            if (i2 >= i6 && i2 < gdaVar.I) {
                qh7Var2 = (qh7) gdaVar.f.get(i2 - i6);
            }
        } else {
            qh7Var2 = (qh7) gdaVar.e.get(i2 - i5);
        }
        return (qh7Var2 == null || qh7Var == null || qh7Var2.I0() == null || qh7Var.I0() == null || qh7Var2.I0().id != qh7Var.I0().id) ? false : true;
    }

    @Override // f6f
    public final int c() {
        return this.j.r;
    }

    @Override // f6f
    public final int d() {
        return this.a;
    }
}

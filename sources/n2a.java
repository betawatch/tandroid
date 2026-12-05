// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class n2a extends hre {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ r2a j;

    public n2a(r2a r2aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = r2aVar;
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

    @Override // hre
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // hre
    public final boolean b(int i, int i2) {
        e97 e97Var;
        r2a r2aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i == this.b && i2 == r2aVar.s) {
                return true;
            }
            if (i == this.c && i2 == r2aVar.y) {
                return true;
            }
        }
        e97 e97Var2 = null;
        int i3 = this.d;
        if (i < i3 || i >= this.e) {
            int i4 = this.g;
            e97Var = (i < i4 || i >= this.h) ? null : (e97) this.i.get(i - i4);
        } else {
            e97Var = (e97) this.f.get(i - i3);
        }
        int i5 = r2aVar.w;
        if (i2 < i5 || i2 >= r2aVar.x) {
            int i6 = r2aVar.E;
            if (i2 >= i6 && i2 < r2aVar.F) {
                e97Var2 = (e97) r2aVar.f.get(i2 - i6);
            }
        } else {
            e97Var2 = (e97) r2aVar.e.get(i2 - i5);
        }
        return (e97Var2 == null || e97Var == null || e97Var2.F0() == null || e97Var.F0() == null || e97Var2.F0().id != e97Var.F0().id) ? false : true;
    }

    @Override // hre
    public final int c() {
        return this.j.r;
    }

    @Override // hre
    public final int d() {
        return this.a;
    }
}

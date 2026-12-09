// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class oda implements Runnable {
    public final /* synthetic */ bd7 E;
    public final /* synthetic */ lq8 F;
    public final /* synthetic */ ArrayList G;
    public final /* synthetic */ ArrayList H;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ long e;
    public final /* synthetic */ pa7 f;
    public final /* synthetic */ pa7 h;
    public final /* synthetic */ zv1 n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ ada w;
    public final /* synthetic */ long x;
    public final /* synthetic */ long y;

    public /* synthetic */ oda(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, pa7 pa7Var, pa7 pa7Var2, zv1 zv1Var, boolean z, int i, ada adaVar, long j2, long j3, bd7 bd7Var, lq8 lq8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = pa7Var;
        this.h = pa7Var2;
        this.n = zv1Var;
        this.r = z;
        this.s = i;
        this.w = adaVar;
        this.x = j2;
        this.y = j3;
        this.E = bd7Var;
        this.F = lq8Var;
        this.G = arrayList4;
        this.H = arrayList5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.b;
        if (isEmpty && arrayList2.isEmpty()) {
            return;
        }
        qfa.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}

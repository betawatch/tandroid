// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class lea implements Runnable {
    public final /* synthetic */ md7 E;
    public final /* synthetic */ br8 F;
    public final /* synthetic */ ArrayList G;
    public final /* synthetic */ ArrayList H;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ long e;
    public final /* synthetic */ xa7 f;
    public final /* synthetic */ xa7 h;
    public final /* synthetic */ vv1 n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ xda w;
    public final /* synthetic */ long x;
    public final /* synthetic */ long y;

    public /* synthetic */ lea(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, xa7 xa7Var, xa7 xa7Var2, vv1 vv1Var, boolean z, int i, xda xdaVar, long j2, long j3, md7 md7Var, br8 br8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = xa7Var;
        this.h = xa7Var2;
        this.n = vv1Var;
        this.r = z;
        this.s = i;
        this.w = xdaVar;
        this.x = j2;
        this.y = j3;
        this.E = md7Var;
        this.F = br8Var;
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
        nga.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}

// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class pea implements Runnable {
    public final /* synthetic */ qd7 E;
    public final /* synthetic */ fr8 F;
    public final /* synthetic */ ArrayList G;
    public final /* synthetic */ ArrayList H;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ long e;
    public final /* synthetic */ bb7 f;
    public final /* synthetic */ bb7 h;
    public final /* synthetic */ vv1 n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ bea w;
    public final /* synthetic */ long x;
    public final /* synthetic */ long y;

    public /* synthetic */ pea(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, bb7 bb7Var, bb7 bb7Var2, vv1 vv1Var, boolean z, int i, bea beaVar, long j2, long j3, qd7 qd7Var, fr8 fr8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = bb7Var;
        this.h = bb7Var2;
        this.n = vv1Var;
        this.r = z;
        this.s = i;
        this.w = beaVar;
        this.x = j2;
        this.y = j3;
        this.E = qd7Var;
        this.F = fr8Var;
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
        rga.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}

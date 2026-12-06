// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class uca implements Runnable {
    public final /* synthetic */ wb7 E;
    public final /* synthetic */ gp8 F;
    public final /* synthetic */ ArrayList G;
    public final /* synthetic */ ArrayList H;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ long e;
    public final /* synthetic */ k97 f;
    public final /* synthetic */ k97 h;
    public final /* synthetic */ vv1 n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ gca w;
    public final /* synthetic */ long x;
    public final /* synthetic */ long y;

    public /* synthetic */ uca(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, k97 k97Var, k97 k97Var2, vv1 vv1Var, boolean z, int i, gca gcaVar, long j2, long j3, wb7 wb7Var, gp8 gp8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = k97Var;
        this.h = k97Var2;
        this.n = vv1Var;
        this.r = z;
        this.s = i;
        this.w = gcaVar;
        this.x = j2;
        this.y = j3;
        this.E = wb7Var;
        this.F = gp8Var;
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
        vea.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}

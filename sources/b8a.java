// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b8a implements Runnable {
    public final /* synthetic */ i87 E;
    public final /* synthetic */ mk8 F;
    public final /* synthetic */ ArrayList G;
    public final /* synthetic */ ArrayList H;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ long e;
    public final /* synthetic */ y57 f;
    public final /* synthetic */ y57 h;
    public final /* synthetic */ ru1 n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ n7a w;
    public final /* synthetic */ long x;
    public final /* synthetic */ long y;

    public /* synthetic */ b8a(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, y57 y57Var, y57 y57Var2, ru1 ru1Var, boolean z, int i, n7a n7aVar, long j2, long j3, i87 i87Var, mk8 mk8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = y57Var;
        this.h = y57Var2;
        this.n = ru1Var;
        this.r = z;
        this.s = i;
        this.w = n7aVar;
        this.x = j2;
        this.y = j3;
        this.E = i87Var;
        this.F = mk8Var;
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
        eaa.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}

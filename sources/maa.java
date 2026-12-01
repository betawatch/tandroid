// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class maa implements Runnable {
    public final /* synthetic */ la7 E;
    public final /* synthetic */ bn8 F;
    public final /* synthetic */ ArrayList G;
    public final /* synthetic */ ArrayList H;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ long e;
    public final /* synthetic */ z77 f;
    public final /* synthetic */ z77 h;
    public final /* synthetic */ dv1 n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ y9a w;
    public final /* synthetic */ long x;
    public final /* synthetic */ long y;

    public /* synthetic */ maa(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, z77 z77Var, z77 z77Var2, dv1 dv1Var, boolean z, int i, y9a y9aVar, long j2, long j3, la7 la7Var, bn8 bn8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = z77Var;
        this.h = z77Var2;
        this.n = dv1Var;
        this.r = z;
        this.s = i;
        this.w = y9aVar;
        this.x = j2;
        this.y = j3;
        this.E = la7Var;
        this.F = bn8Var;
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
        oca.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}

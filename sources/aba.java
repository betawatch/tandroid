// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aba implements Runnable {
    public final /* synthetic */ db7 E;
    public final /* synthetic */ pn8 F;
    public final /* synthetic */ ArrayList G;
    public final /* synthetic */ ArrayList H;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ long e;
    public final /* synthetic */ s87 f;
    public final /* synthetic */ s87 h;
    public final /* synthetic */ qv1 n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ maa w;
    public final /* synthetic */ long x;
    public final /* synthetic */ long y;

    public /* synthetic */ aba(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, s87 s87Var, s87 s87Var2, qv1 qv1Var, boolean z, int i, maa maaVar, long j2, long j3, db7 db7Var, pn8 pn8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = s87Var;
        this.h = s87Var2;
        this.n = qv1Var;
        this.r = z;
        this.s = i;
        this.w = maaVar;
        this.x = j2;
        this.y = j3;
        this.E = db7Var;
        this.F = pn8Var;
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
        cda.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}

// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class laa implements Runnable {
    public final /* synthetic */ la7 E;
    public final /* synthetic */ an8 F;
    public final /* synthetic */ ArrayList G;
    public final /* synthetic */ ArrayList H;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ long e;
    public final /* synthetic */ a87 f;
    public final /* synthetic */ a87 h;
    public final /* synthetic */ dv1 n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ x9a w;
    public final /* synthetic */ long x;
    public final /* synthetic */ long y;

    public /* synthetic */ laa(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, a87 a87Var, a87 a87Var2, dv1 dv1Var, boolean z, int i, x9a x9aVar, long j2, long j3, la7 la7Var, an8 an8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = a87Var;
        this.h = a87Var2;
        this.n = dv1Var;
        this.r = z;
        this.s = i;
        this.w = x9aVar;
        this.x = j2;
        this.y = j3;
        this.E = la7Var;
        this.F = an8Var;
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
        nca.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}

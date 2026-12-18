// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class mma implements Runnable {
    public final /* synthetic */ ij7 H;
    public final /* synthetic */ yx8 I;
    public final /* synthetic */ ArrayList J;
    public final /* synthetic */ ArrayList K;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ long e;
    public final /* synthetic */ ug7 f;
    public final /* synthetic */ ug7 h;
    public final /* synthetic */ ow1 n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ yla w;
    public final /* synthetic */ long x;
    public final /* synthetic */ long y;

    public /* synthetic */ mma(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, ug7 ug7Var, ug7 ug7Var2, ow1 ow1Var, boolean z, int i, yla ylaVar, long j2, long j3, ij7 ij7Var, yx8 yx8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = ug7Var;
        this.h = ug7Var2;
        this.n = ow1Var;
        this.r = z;
        this.s = i;
        this.w = ylaVar;
        this.x = j2;
        this.y = j3;
        this.H = ij7Var;
        this.I = yx8Var;
        this.J = arrayList4;
        this.K = arrayList5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.b;
        if (isEmpty && arrayList2.isEmpty()) {
            return;
        }
        noa.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.H, this.I, this.w, null, null, arrayList, this.d, arrayList2, null, this.J, this.K, null, this.r, false);
    }
}

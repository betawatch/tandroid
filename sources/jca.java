// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class jca implements Runnable {
    public final /* synthetic */ qb7 E;
    public final /* synthetic */ yo8 F;
    public final /* synthetic */ ArrayList G;
    public final /* synthetic */ ArrayList H;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ long e;
    public final /* synthetic */ e97 f;
    public final /* synthetic */ e97 h;
    public final /* synthetic */ qv1 n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ vba w;
    public final /* synthetic */ long x;
    public final /* synthetic */ long y;

    public /* synthetic */ jca(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, e97 e97Var, e97 e97Var2, qv1 qv1Var, boolean z, int i, vba vbaVar, long j2, long j3, qb7 qb7Var, yo8 yo8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = e97Var;
        this.h = e97Var2;
        this.n = qv1Var;
        this.r = z;
        this.s = i;
        this.w = vbaVar;
        this.x = j2;
        this.y = j3;
        this.E = qb7Var;
        this.F = yo8Var;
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
        kea.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}

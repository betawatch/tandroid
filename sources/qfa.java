// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class qfa implements Runnable {
    public final /* synthetic */ ne7 H;
    public final /* synthetic */ os8 I;
    public final /* synthetic */ ArrayList J;
    public final /* synthetic */ ArrayList K;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ j5 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ long e;
    public final /* synthetic */ dc7 f;
    public final /* synthetic */ dc7 h;
    public final /* synthetic */ pv1 n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ zea w;
    public final /* synthetic */ long x;
    public final /* synthetic */ long y;

    public /* synthetic */ qfa(ArrayList arrayList, ArrayList arrayList2, j5 j5Var, ArrayList arrayList3, long j, dc7 dc7Var, dc7 dc7Var2, pv1 pv1Var, boolean z, int i, zea zeaVar, long j2, long j3, ne7 ne7Var, os8 os8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = j5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = dc7Var;
        this.h = dc7Var2;
        this.n = pv1Var;
        this.r = z;
        this.s = i;
        this.w = zeaVar;
        this.x = j2;
        this.y = j3;
        this.H = ne7Var;
        this.I = os8Var;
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
        oha.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.H, this.I, this.w, null, null, arrayList, this.d, arrayList2, null, this.J, this.K, null, this.r, false);
    }
}

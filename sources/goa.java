// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class goa implements Runnable {
    public final /* synthetic */ uk7 H;
    public final /* synthetic */ lz8 I;
    public final /* synthetic */ ArrayList J;
    public final /* synthetic */ ArrayList K;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ long e;
    public final /* synthetic */ fi7 f;
    public final /* synthetic */ fi7 h;
    public final /* synthetic */ nx1 n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ pna w;
    public final /* synthetic */ long x;
    public final /* synthetic */ long y;

    public /* synthetic */ goa(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, fi7 fi7Var, fi7 fi7Var2, nx1 nx1Var, boolean z, int i, pna pnaVar, long j2, long j3, uk7 uk7Var, lz8 lz8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = fi7Var;
        this.h = fi7Var2;
        this.n = nx1Var;
        this.r = z;
        this.s = i;
        this.w = pnaVar;
        this.x = j2;
        this.y = j3;
        this.H = uk7Var;
        this.I = lz8Var;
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
        eqa.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.H, this.I, this.w, null, null, arrayList, this.d, arrayList2, null, this.J, this.K, null, this.r, false);
    }
}

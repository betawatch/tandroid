// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class h9a implements Runnable {
    public final /* synthetic */ ha7 H;
    public final /* synthetic */ tn8 I;
    public final /* synthetic */ ArrayList J;
    public final /* synthetic */ ArrayList K;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ l5 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ long e;
    public final /* synthetic */ z77 f;
    public final /* synthetic */ z77 h;
    public final /* synthetic */ nu1 n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ v8a w;
    public final /* synthetic */ long x;
    public final /* synthetic */ long y;

    public /* synthetic */ h9a(ArrayList arrayList, ArrayList arrayList2, l5 l5Var, ArrayList arrayList3, long j, z77 z77Var, z77 z77Var2, nu1 nu1Var, boolean z, int i, v8a v8aVar, long j2, long j3, ha7 ha7Var, tn8 tn8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = l5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = z77Var;
        this.h = z77Var2;
        this.n = nu1Var;
        this.r = z;
        this.s = i;
        this.w = v8aVar;
        this.x = j2;
        this.y = j3;
        this.H = ha7Var;
        this.I = tn8Var;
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
        hba.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.H, this.I, this.w, null, null, null, arrayList, this.d, arrayList2, null, this.J, this.K, this.r, false);
    }
}

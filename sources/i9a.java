// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i9a implements Runnable {
    public final /* synthetic */ k97 E;
    public final /* synthetic */ vl8 F;
    public final /* synthetic */ ArrayList G;
    public final /* synthetic */ ArrayList H;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ long e;
    public final /* synthetic */ a77 f;
    public final /* synthetic */ a77 h;
    public final /* synthetic */ ru1 n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ u8a w;
    public final /* synthetic */ long x;
    public final /* synthetic */ long y;

    public /* synthetic */ i9a(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, a77 a77Var, a77 a77Var2, ru1 ru1Var, boolean z, int i, u8a u8aVar, long j2, long j3, k97 k97Var, vl8 vl8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = a77Var;
        this.h = a77Var2;
        this.n = ru1Var;
        this.r = z;
        this.s = i;
        this.w = u8aVar;
        this.x = j2;
        this.y = j3;
        this.E = k97Var;
        this.F = vl8Var;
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
        kba.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}

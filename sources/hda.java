// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class hda implements Runnable {
    public final /* synthetic */ pc7 E;
    public final /* synthetic */ bq8 F;
    public final /* synthetic */ ArrayList G;
    public final /* synthetic */ ArrayList H;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ long e;
    public final /* synthetic */ ca7 f;
    public final /* synthetic */ ca7 h;
    public final /* synthetic */ wv1 n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ tca w;
    public final /* synthetic */ long x;
    public final /* synthetic */ long y;

    public /* synthetic */ hda(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, ca7 ca7Var, ca7 ca7Var2, wv1 wv1Var, boolean z, int i, tca tcaVar, long j2, long j3, pc7 pc7Var, bq8 bq8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = ca7Var;
        this.h = ca7Var2;
        this.n = wv1Var;
        this.r = z;
        this.s = i;
        this.w = tcaVar;
        this.x = j2;
        this.y = j3;
        this.E = pc7Var;
        this.F = bq8Var;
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
        ifa.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}

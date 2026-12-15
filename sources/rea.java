// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class rea implements Runnable {
    public final /* synthetic */ sd7 E;
    public final /* synthetic */ hr8 F;
    public final /* synthetic */ ArrayList G;
    public final /* synthetic */ ArrayList H;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ long e;
    public final /* synthetic */ db7 f;
    public final /* synthetic */ db7 h;
    public final /* synthetic */ vv1 n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ dea w;
    public final /* synthetic */ long x;
    public final /* synthetic */ long y;

    public /* synthetic */ rea(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, db7 db7Var, db7 db7Var2, vv1 vv1Var, boolean z, int i, dea deaVar, long j2, long j3, sd7 sd7Var, hr8 hr8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = db7Var;
        this.h = db7Var2;
        this.n = vv1Var;
        this.r = z;
        this.s = i;
        this.w = deaVar;
        this.x = j2;
        this.y = j3;
        this.E = sd7Var;
        this.F = hr8Var;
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
        tga.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}

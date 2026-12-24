// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qga implements Runnable {
    public final /* synthetic */ te7 E;
    public final /* synthetic */ xs8 F;
    public final /* synthetic */ ArrayList G;
    public final /* synthetic */ ArrayList H;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ long e;
    public final /* synthetic */ fc7 f;
    public final /* synthetic */ fc7 h;
    public final /* synthetic */ ov1 n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ zfa w;
    public final /* synthetic */ long x;
    public final /* synthetic */ long y;

    public /* synthetic */ qga(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, fc7 fc7Var, fc7 fc7Var2, ov1 ov1Var, boolean z, int i, zfa zfaVar, long j2, long j3, te7 te7Var, xs8 xs8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = fc7Var;
        this.h = fc7Var2;
        this.n = ov1Var;
        this.r = z;
        this.s = i;
        this.w = zfaVar;
        this.x = j2;
        this.y = j3;
        this.E = te7Var;
        this.F = xs8Var;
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
        pia.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}

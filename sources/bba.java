// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bba implements Runnable {
    public final /* synthetic */ eb7 E;
    public final /* synthetic */ qn8 F;
    public final /* synthetic */ ArrayList G;
    public final /* synthetic */ ArrayList H;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ long e;
    public final /* synthetic */ t87 f;
    public final /* synthetic */ t87 h;
    public final /* synthetic */ qv1 n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ naa w;
    public final /* synthetic */ long x;
    public final /* synthetic */ long y;

    public /* synthetic */ bba(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, t87 t87Var, t87 t87Var2, qv1 qv1Var, boolean z, int i, naa naaVar, long j2, long j3, eb7 eb7Var, qn8 qn8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = t87Var;
        this.h = t87Var2;
        this.n = qv1Var;
        this.r = z;
        this.s = i;
        this.w = naaVar;
        this.x = j2;
        this.y = j3;
        this.E = eb7Var;
        this.F = qn8Var;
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
        dda.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}

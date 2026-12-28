// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class b5b implements d8f {
    public final /* synthetic */ o5b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ d8f d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ wie f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ xa7 i;
    public final /* synthetic */ l4c j;
    public final /* synthetic */ bfd k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ b5b(o5b o5bVar, long j, boolean[] zArr, d8f d8fVar, Context context, wie wieVar, boolean z, String str, xa7 xa7Var, l4c l4cVar, bfd bfdVar, int i, long j2) {
        this.a = o5bVar;
        this.b = j;
        this.c = zArr;
        this.d = d8fVar;
        this.e = context;
        this.f = wieVar;
        this.g = z;
        this.h = str;
        this.i = xa7Var;
        this.j = l4cVar;
        this.k = bfdVar;
        this.l = i;
        this.m = j2;
    }

    @Override // d8f
    public final void a(Object obj) {
        d8f d8fVar = (d8f) obj;
        o5b o5bVar = this.a;
        long j = o5bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        d8f d8fVar2 = this.d;
        xa7 xa7Var = this.i;
        l4c l4cVar = this.j;
        bfd bfdVar = this.k;
        int i = this.l;
        if (j >= j2) {
            o5bVar.Y(xa7Var, l4cVar, bfdVar, new b4b(o5bVar, i, d8fVar, zArr, d8fVar2));
            return;
        }
        boolean p5 = gj7.w1(o5bVar.a).p5();
        Context context = this.e;
        wie wieVar = this.f;
        if (p5) {
            boolean[] zArr2 = {false};
            h7b h7bVar = new h7b(context, wieVar, j2, this.g ? 9 : 0, this.h, new ez1(o5bVar, zArr2, xa7Var, l4cVar, bfdVar, zArr, i, d8fVar2, d8fVar), this.m);
            h7bVar.setOnDismissListener(new dw0(o5bVar, d8fVar, zArr2, zArr, d8fVar2, (byte) 2));
            h7bVar.show();
            return;
        }
        if (d8fVar != null) {
            d8fVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && d8fVar2 != null) {
            d8fVar2.a("cancelled");
            zArr[0] = true;
        }
        o5b.d0(context, wieVar);
    }
}

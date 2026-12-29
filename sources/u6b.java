// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class u6b implements ubf {
    public final /* synthetic */ h7b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ ubf d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ ule f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ dc7 i;
    public final /* synthetic */ c7c j;
    public final /* synthetic */ vhd k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ u6b(h7b h7bVar, long j, boolean[] zArr, ubf ubfVar, Context context, ule uleVar, boolean z, String str, dc7 dc7Var, c7c c7cVar, vhd vhdVar, int i, long j2) {
        this.a = h7bVar;
        this.b = j;
        this.c = zArr;
        this.d = ubfVar;
        this.e = context;
        this.f = uleVar;
        this.g = z;
        this.h = str;
        this.i = dc7Var;
        this.j = c7cVar;
        this.k = vhdVar;
        this.l = i;
        this.m = j2;
    }

    @Override // ubf
    public final void a(Object obj) {
        ubf ubfVar = (ubf) obj;
        h7b h7bVar = this.a;
        long j = h7bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        ubf ubfVar2 = this.d;
        dc7 dc7Var = this.i;
        c7c c7cVar = this.j;
        vhd vhdVar = this.k;
        int i = this.l;
        if (j >= j2) {
            h7bVar.Y(dc7Var, c7cVar, vhdVar, new u5b(h7bVar, i, ubfVar, zArr, ubfVar2));
            return;
        }
        boolean n5 = mk7.w1(h7bVar.a).n5();
        Context context = this.e;
        ule uleVar = this.f;
        if (n5) {
            boolean[] zArr2 = {false};
            a9b a9bVar = new a9b(context, uleVar, j2, this.g ? 9 : 0, this.h, new fz1(h7bVar, zArr2, dc7Var, c7cVar, vhdVar, zArr, i, ubfVar2, ubfVar), this.m);
            a9bVar.setOnDismissListener(new dw0(h7bVar, ubfVar, zArr2, zArr, ubfVar2, (byte) 2));
            a9bVar.show();
            return;
        }
        if (ubfVar != null) {
            ubfVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && ubfVar2 != null) {
            ubfVar2.a("cancelled");
            zArr[0] = true;
        }
        h7b.d0(context, uleVar);
    }
}

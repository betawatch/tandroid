// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class t6b implements ubf {
    public final /* synthetic */ h7b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ nbf e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ ule g;
    public final /* synthetic */ lyb h;
    public final /* synthetic */ String i;

    public /* synthetic */ t6b(h7b h7bVar, long j, int i, boolean[] zArr, nbf nbfVar, Context context, ule uleVar, lyb lybVar, String str) {
        this.a = h7bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = nbfVar;
        this.f = context;
        this.g = uleVar;
        this.h = lybVar;
        this.i = str;
    }

    @Override // ubf
    public final void a(Object obj) {
        ubf ubfVar = (ubf) obj;
        h7b h7bVar = this.a;
        long j = h7bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        nbf nbfVar = this.e;
        lyb lybVar = this.h;
        String str = this.i;
        if (j >= j2) {
            h7bVar.Z(str, lybVar, new l5b(ubfVar, zArr, nbfVar));
            return;
        }
        boolean n5 = mk7.w1(this.c).n5();
        Context context = this.f;
        ule uleVar = this.g;
        if (n5) {
            boolean[] zArr2 = {false};
            a9b a9bVar = new a9b(context, uleVar, j2, 1, lybVar.title, new di7((Object) h7bVar, (Object) zArr2, (Object) str, (Object) lybVar, (Object) zArr, (Object) nbfVar, (Object) ubfVar, (byte) 18), 0L);
            a9bVar.setOnDismissListener(new dw0(h7bVar, ubfVar, zArr2, zArr, nbfVar, (byte) 3));
            a9bVar.show();
            return;
        }
        if (ubfVar != null) {
            ubfVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            nbfVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        h7b.d0(context, uleVar);
    }
}

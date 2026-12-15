// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class agc {
    public final /* synthetic */ jgc a;
    public final /* synthetic */ mgc b;

    public agc(mgc mgcVar, jgc jgcVar) {
        this.b = mgcVar;
        this.a = jgcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        mgc mgcVar = this.b;
        cgc cgcVar = mgcVar.n;
        if (z) {
            jg9 adapter = cgcVar.getAdapter();
            yeb yebVar = mgcVar.w;
            if (adapter == yebVar) {
                return;
            } else {
                cgcVar.setAdapter(yebVar);
            }
        } else {
            jg9 adapter2 = cgcVar.getAdapter();
            lgc lgcVar = mgcVar.s;
            if (adapter2 == lgcVar) {
                return;
            } else {
                cgcVar.setAdapter(lgcVar);
            }
        }
        if (cgcVar.getAdapter().b() > 0) {
            mgcVar.r.h1(0, bm.M(58.0f) + (-cgcVar.getPaddingTop()) + mgcVar.F, false);
        }
    }
}

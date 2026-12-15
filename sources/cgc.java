// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cgc {
    public final /* synthetic */ lgc a;
    public final /* synthetic */ ogc b;

    public cgc(ogc ogcVar, lgc lgcVar) {
        this.b = ogcVar;
        this.a = lgcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        ogc ogcVar = this.b;
        egc egcVar = ogcVar.n;
        if (z) {
            lg9 adapter = egcVar.getAdapter();
            afb afbVar = ogcVar.w;
            if (adapter == afbVar) {
                return;
            } else {
                egcVar.setAdapter(afbVar);
            }
        } else {
            lg9 adapter2 = egcVar.getAdapter();
            ngc ngcVar = ogcVar.s;
            if (adapter2 == ngcVar) {
                return;
            } else {
                egcVar.setAdapter(ngcVar);
            }
        }
        if (egcVar.getAdapter().b() > 0) {
            ogcVar.r.h1(0, bm.M(58.0f) + (-egcVar.getPaddingTop()) + ogcVar.F, false);
        }
    }
}

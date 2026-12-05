// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class edc {
    public final /* synthetic */ ndc a;
    public final /* synthetic */ qdc b;

    public edc(qdc qdcVar, ndc ndcVar) {
        this.b = qdcVar;
        this.a = ndcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        qdc qdcVar = this.b;
        gdc gdcVar = qdcVar.n;
        if (z) {
            yd9 adapter = gdcVar.getAdapter();
            gcb gcbVar = qdcVar.w;
            if (adapter == gcbVar) {
                return;
            } else {
                gdcVar.setAdapter(gcbVar);
            }
        } else {
            yd9 adapter2 = gdcVar.getAdapter();
            pdc pdcVar = qdcVar.s;
            if (adapter2 == pdcVar) {
                return;
            } else {
                gdcVar.setAdapter(pdcVar);
            }
        }
        if (gdcVar.getAdapter().b() > 0) {
            qdcVar.r.h1(0, pl.M(58.0f) + (-gdcVar.getPaddingTop()) + qdcVar.F, false);
        }
    }
}

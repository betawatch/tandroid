// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class osc implements pf9, qf9 {
    public final /* synthetic */ usc a;

    public /* synthetic */ osc(usc uscVar) {
        this.a = uscVar;
    }

    @Override // qf9
    public final boolean c(int i, View view) {
        kmc kmcVar = this.a.b;
        if (kmcVar == null) {
            return false;
        }
        return ((Boolean) kmcVar.f(Integer.valueOf(((ssc) view).a.a), view)).booleanValue();
    }

    @Override // pf9
    public final void g(float f, float f2, int i, View view) {
        usc uscVar = this.a;
        tsc tscVar = uscVar.E;
        if (tscVar == null || tscVar.b()) {
            ssc sscVar = (ssc) view;
            if (i != uscVar.G || uscVar.E == null) {
                kmc kmcVar = uscVar.m0;
                if (kmcVar == null || !((Boolean) kmcVar.f(Integer.valueOf(sscVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    uscVar.f(sscVar.a.a, i);
                }
            }
        }
    }

    @Override // pf9
    public final boolean z(View view) {
        return false;
    }

    @Override // pf9
    public final void l(View view, float f, float f2) {
    }
}

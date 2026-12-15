// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t2a implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x2a b;

    public /* synthetic */ t2a(x2a x2aVar, byte b) {
        this.a = b;
        this.b = x2aVar;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        x2a x2aVar = this.b;
        switch (b) {
            case 0:
                w2a w2aVar = (w2a) obj;
                x2aVar.I = null;
                x2aVar.F = w2aVar;
                x2aVar.E = w2aVar != null;
                x2aVar.a();
                x2aVar.invalidate();
                wjb wjbVar = x2aVar.b;
                if (wjbVar != null) {
                    wjbVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                w2a w2aVar2 = x2aVar.F;
                if (w2aVar2 != null || eVar == null) {
                    w2aVar2.c(eVar);
                    break;
                }
        }
    }
}

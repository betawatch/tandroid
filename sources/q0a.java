// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q0a implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u0a b;

    public /* synthetic */ q0a(u0a u0aVar, byte b) {
        this.a = b;
        this.b = u0aVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        u0a u0aVar = this.b;
        switch (b) {
            case 0:
                t0a t0aVar = (t0a) obj;
                u0aVar.I = null;
                u0aVar.F = t0aVar;
                u0aVar.E = t0aVar != null;
                u0aVar.a();
                u0aVar.invalidate();
                khb khbVar = u0aVar.b;
                if (khbVar != null) {
                    khbVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                t0a t0aVar2 = u0aVar.F;
                if (t0aVar2 != null || eVar == null) {
                    t0aVar2.c(eVar);
                    break;
                }
        }
    }
}

// default package

import android.view.View;
import org.telegram.tlgen.TLMethod_messages_updateDialogFilter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii4 implements vd, rh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj4 b;

    public /* synthetic */ ii4(kj4 kj4Var, byte b) {
        this.a = b;
        this.b = kj4Var;
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        kj4 kj4Var = this.b;
        cj4 cj4Var = (cj4) kj4Var.Q.get(i);
        if (cj4Var == null || !(view instanceof wnc)) {
            return false;
        }
        wnc wncVar = (wnc) view;
        kj4Var.C0(cj4Var, wncVar.getName(), wncVar.getCurrentObject(), cj4Var.g);
        return true;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        kj4 kj4Var = this.b;
        switch (b) {
            case 0:
                kj4Var.x0();
                break;
            case 1:
            default:
                kj4Var.finishFragment();
                break;
            case 2:
                byte b2 = 3;
                de deVar2 = null;
                if (kj4Var.getParentActivity() != null) {
                    de deVar3 = new de(3, null, kj4Var.getParentActivity());
                    deVar3.j0 = false;
                    deVar3.show();
                    deVar2 = deVar3;
                }
                TLMethod_messages_updateDialogFilter tLMethod_messages_updateDialogFilter = new TLMethod_messages_updateDialogFilter();
                tLMethod_messages_updateDialogFilter.id = kj4Var.r.a;
                kj4Var.getConnectionsManager().sendRequest(tLMethod_messages_updateDialogFilter, new oz3(kj4Var, deVar2, b2));
                break;
            case 3:
                kj4Var.x0();
                break;
        }
    }
}

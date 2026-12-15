// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class n51 extends xw3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ e G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n51(p51 p51Var, Context context, String str, int i, rxb rxbVar, byte b) {
        super(context, str, false, false, i, rxbVar);
        this.F = b;
        switch (b) {
            case 1:
                this.G = p51Var;
                super(context, str, true, false, i, rxbVar);
                break;
            default:
                this.G = p51Var;
                break;
        }
    }

    @Override // xw3
    public final void a(boolean z) {
        za zaVar;
        za zaVar2;
        byte b = this.F;
        e eVar = this.G;
        switch (b) {
            case 0:
                if (z && (zaVar = ((p51) eVar).a) != null) {
                    zaVar.D0(2);
                    break;
                }
                break;
            case 1:
                if (z && (zaVar2 = ((p51) eVar).a) != null) {
                    zaVar2.D0(3);
                    break;
                }
                break;
        }
    }

    @Override // xw3
    public final void b(Editable editable) {
        n51 n51Var;
        byte b = this.F;
        e eVar = this.G;
        switch (b) {
            case 0:
                p51 p51Var = (p51) eVar;
                p51Var.n.c(p51Var.s.getText().toString(), p51Var.w.getText().toString());
                p51Var.h0(true);
                break;
            case 1:
                p51 p51Var2 = (p51) eVar;
                p51Var2.n.c(p51Var2.s.getText().toString(), p51Var2.w.getText().toString());
                p51Var2.h0(true);
                break;
            default:
                vf1 vf1Var = (vf1) eVar;
                bva bvaVar = vf1Var.c;
                if (bvaVar != null && (n51Var = vf1Var.a) != null) {
                    bvaVar.a(!TextUtils.isEmpty(n51Var.getText()), true);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n51(vf1 vf1Var, Context context, String str, rxb rxbVar) {
        super(context, str, false, false, -1, rxbVar);
        this.F = (byte) 2;
        this.G = vf1Var;
    }
}

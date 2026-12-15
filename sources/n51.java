// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class n51 extends ax3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ e G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n51(p51 p51Var, Context context, String str, int i, cyb cybVar, byte b) {
        super(context, str, false, false, i, cybVar);
        this.F = b;
        switch (b) {
            case 1:
                this.G = p51Var;
                super(context, str, true, false, i, cybVar);
                break;
            default:
                this.G = p51Var;
                break;
        }
    }

    @Override // ax3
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

    @Override // ax3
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
                hva hvaVar = vf1Var.c;
                if (hvaVar != null && (n51Var = vf1Var.a) != null) {
                    hvaVar.a(!TextUtils.isEmpty(n51Var.getText()), true);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n51(vf1 vf1Var, Context context, String str, cyb cybVar) {
        super(context, str, false, false, -1, cybVar);
        this.F = (byte) 2;
        this.G = vf1Var;
    }
}

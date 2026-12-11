// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class n51 extends jw3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ e G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n51(p51 p51Var, Context context, String str, int i, ewb ewbVar, byte b) {
        super(context, str, false, false, i, ewbVar);
        this.F = b;
        switch (b) {
            case 1:
                this.G = p51Var;
                super(context, str, true, false, i, ewbVar);
                break;
            default:
                this.G = p51Var;
                break;
        }
    }

    @Override // jw3
    public final void a(boolean z) {
        ya yaVar;
        ya yaVar2;
        byte b = this.F;
        e eVar = this.G;
        switch (b) {
            case 0:
                if (z && (yaVar = ((p51) eVar).a) != null) {
                    yaVar.C0(2);
                    break;
                }
                break;
            case 1:
                if (z && (yaVar2 = ((p51) eVar).a) != null) {
                    yaVar2.C0(3);
                    break;
                }
                break;
        }
    }

    @Override // jw3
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
                rf1 rf1Var = (rf1) eVar;
                tta ttaVar = rf1Var.c;
                if (ttaVar != null && (n51Var = rf1Var.a) != null) {
                    ttaVar.a(!TextUtils.isEmpty(n51Var.getText()), true);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n51(rf1 rf1Var, Context context, String str, ewb ewbVar) {
        super(context, str, false, false, -1, ewbVar);
        this.F = (byte) 2;
        this.G = rf1Var;
    }
}

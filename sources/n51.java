// default package

import android.content.Context;
import android.text.Editable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class n51 extends lw3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ p51 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n51(p51 p51Var, Context context, String str, int i, iwb iwbVar, byte b) {
        super(context, str, false, false, i, iwbVar);
        this.F = b;
        switch (b) {
            case 1:
                this.G = p51Var;
                super(context, str, true, false, i, iwbVar);
                break;
            default:
                this.G = p51Var;
                break;
        }
    }

    @Override // lw3
    public final void a(boolean z) {
        za zaVar;
        za zaVar2;
        byte b = this.F;
        p51 p51Var = this.G;
        switch (b) {
            case 0:
                if (z && (zaVar = p51Var.a) != null) {
                    zaVar.C0(2);
                    break;
                }
                break;
            default:
                if (z && (zaVar2 = p51Var.a) != null) {
                    zaVar2.C0(3);
                    break;
                }
                break;
        }
    }

    @Override // lw3
    public final void b(Editable editable) {
        byte b = this.F;
        p51 p51Var = this.G;
        switch (b) {
            case 0:
                p51Var.n.c(p51Var.s.getText().toString(), p51Var.w.getText().toString());
                p51Var.g0(true);
                break;
            default:
                p51Var.n.c(p51Var.s.getText().toString(), p51Var.w.getText().toString());
                p51Var.g0(true);
                break;
        }
    }
}

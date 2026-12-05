// default package

import android.content.Context;
import android.text.Editable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class d51 extends dw3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ f51 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d51(f51 f51Var, Context context, String str, int i, hvb hvbVar, byte b) {
        super(context, str, false, false, i, hvbVar);
        this.F = b;
        switch (b) {
            case 1:
                this.G = f51Var;
                super(context, str, true, false, i, hvbVar);
                break;
            default:
                this.G = f51Var;
                break;
        }
    }

    @Override // dw3
    public final void a(boolean z) {
        wa waVar;
        wa waVar2;
        byte b = this.F;
        f51 f51Var = this.G;
        switch (b) {
            case 0:
                if (z && (waVar = f51Var.a) != null) {
                    waVar.C0(2);
                    break;
                }
                break;
            default:
                if (z && (waVar2 = f51Var.a) != null) {
                    waVar2.C0(3);
                    break;
                }
                break;
        }
    }

    @Override // dw3
    public final void b(Editable editable) {
        byte b = this.F;
        f51 f51Var = this.G;
        switch (b) {
            case 0:
                f51Var.n.c(f51Var.s.getText().toString(), f51Var.w.getText().toString());
                f51Var.g0(true);
                break;
            default:
                f51Var.n.c(f51Var.s.getText().toString(), f51Var.w.getText().toString());
                f51Var.g0(true);
                break;
        }
    }
}

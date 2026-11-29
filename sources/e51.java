// default package

import android.content.Context;
import android.text.Editable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class e51 extends iv3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ g51 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e51(g51 g51Var, Context context, String str, int i, wqb wqbVar, byte b) {
        super(context, str, false, false, i, wqbVar);
        this.F = b;
        switch (b) {
            case 1:
                this.G = g51Var;
                super(context, str, true, false, i, wqbVar);
                break;
            default:
                this.G = g51Var;
                break;
        }
    }

    @Override // iv3
    public final void a(boolean z) {
        wa waVar;
        wa waVar2;
        byte b = this.F;
        g51 g51Var = this.G;
        switch (b) {
            case 0:
                if (z && (waVar = g51Var.a) != null) {
                    waVar.A0(2);
                    break;
                }
                break;
            default:
                if (z && (waVar2 = g51Var.a) != null) {
                    waVar2.A0(3);
                    break;
                }
                break;
        }
    }

    @Override // iv3
    public final void b(Editable editable) {
        byte b = this.F;
        g51 g51Var = this.G;
        switch (b) {
            case 0:
                g51Var.n.c(g51Var.s.getText().toString(), g51Var.w.getText().toString());
                g51Var.g0(true);
                break;
            default:
                g51Var.n.c(g51Var.s.getText().toString(), g51Var.w.getText().toString());
                g51Var.g0(true);
                break;
        }
    }
}

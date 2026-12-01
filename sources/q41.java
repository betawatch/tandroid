// default package

import android.content.Context;
import android.text.Editable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class q41 extends hv3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ s41 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q41(s41 s41Var, Context context, String str, int i, atb atbVar, byte b) {
        super(context, str, false, false, i, atbVar);
        this.F = b;
        switch (b) {
            case 1:
                this.G = s41Var;
                super(context, str, true, false, i, atbVar);
                break;
            default:
                this.G = s41Var;
                break;
        }
    }

    @Override // hv3
    public final void a(boolean z) {
        va vaVar;
        va vaVar2;
        byte b = this.F;
        s41 s41Var = this.G;
        switch (b) {
            case 0:
                if (z && (vaVar = s41Var.a) != null) {
                    vaVar.C0(2);
                    break;
                }
                break;
            default:
                if (z && (vaVar2 = s41Var.a) != null) {
                    vaVar2.C0(3);
                    break;
                }
                break;
        }
    }

    @Override // hv3
    public final void b(Editable editable) {
        byte b = this.F;
        s41 s41Var = this.G;
        switch (b) {
            case 0:
                s41Var.n.c(s41Var.s.getText().toString(), s41Var.w.getText().toString());
                s41Var.g0(true);
                break;
            default:
                s41Var.n.c(s41Var.s.getText().toString(), s41Var.w.getText().toString());
                s41Var.g0(true);
                break;
        }
    }
}

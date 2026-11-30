// default package

import android.content.Context;
import android.text.Editable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class f41 extends ju3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ h41 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f41(h41 h41Var, Context context, String str, int i, kqb kqbVar, byte b) {
        super(context, str, false, false, i, kqbVar);
        this.F = b;
        switch (b) {
            case 1:
                this.G = h41Var;
                super(context, str, true, false, i, kqbVar);
                break;
            default:
                this.G = h41Var;
                break;
        }
    }

    @Override // ju3
    public final void a(boolean z) {
        va vaVar;
        va vaVar2;
        byte b = this.F;
        h41 h41Var = this.G;
        switch (b) {
            case 0:
                if (z && (vaVar = h41Var.a) != null) {
                    vaVar.B0(2);
                    break;
                }
                break;
            default:
                if (z && (vaVar2 = h41Var.a) != null) {
                    vaVar2.B0(3);
                    break;
                }
                break;
        }
    }

    @Override // ju3
    public final void b(Editable editable) {
        byte b = this.F;
        h41 h41Var = this.G;
        switch (b) {
            case 0:
                h41Var.n.c(h41Var.s.getText().toString(), h41Var.w.getText().toString());
                h41Var.e0(true);
                break;
            default:
                h41Var.n.c(h41Var.s.getText().toString(), h41Var.w.getText().toString());
                h41Var.e0(true);
                break;
        }
    }
}

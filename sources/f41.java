// default package

import android.content.Context;
import android.text.Editable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class f41 extends nu3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ h41 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f41(h41 h41Var, Context context, String str, int i, trb trbVar, byte b) {
        super(context, str, false, false, i, trbVar);
        this.F = b;
        switch (b) {
            case 1:
                this.G = h41Var;
                super(context, str, true, false, i, trbVar);
                break;
            default:
                this.G = h41Var;
                break;
        }
    }

    @Override // nu3
    public final void a(boolean z) {
        wa waVar;
        wa waVar2;
        byte b = this.F;
        h41 h41Var = this.G;
        switch (b) {
            case 0:
                if (z && (waVar = h41Var.a) != null) {
                    waVar.B0(2);
                    break;
                }
                break;
            default:
                if (z && (waVar2 = h41Var.a) != null) {
                    waVar2.B0(3);
                    break;
                }
                break;
        }
    }

    @Override // nu3
    public final void b(Editable editable) {
        byte b = this.F;
        h41 h41Var = this.G;
        switch (b) {
            case 0:
                h41Var.n.c(h41Var.s.getText().toString(), h41Var.w.getText().toString());
                h41Var.f0(true);
                break;
            default:
                h41Var.n.c(h41Var.s.getText().toString(), h41Var.w.getText().toString());
                h41Var.f0(true);
                break;
        }
    }
}

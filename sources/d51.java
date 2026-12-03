// default package

import android.content.Context;
import android.text.Editable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class d51 extends cw3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ f51 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d51(f51 f51Var, Context context, String str, int i, stb stbVar, byte b) {
        super(context, str, false, false, i, stbVar);
        this.F = b;
        switch (b) {
            case 1:
                this.G = f51Var;
                super(context, str, true, false, i, stbVar);
                break;
            default:
                this.G = f51Var;
                break;
        }
    }

    @Override // cw3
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

    @Override // cw3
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

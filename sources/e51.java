// default package

import android.content.Context;
import android.text.Editable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e51 extends qu3 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ g51 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e51(g51 g51Var, Context context, String str, int i, ave aveVar, byte b) {
        super(context, str, false, false, i, aveVar);
        this.I = b;
        switch (b) {
            case 1:
                this.J = g51Var;
                super(context, str, true, false, i, aveVar);
                break;
            default:
                this.J = g51Var;
                break;
        }
    }

    @Override // qu3
    public final void a(boolean z) {
        za zaVar;
        za zaVar2;
        byte b = this.I;
        g51 g51Var = this.J;
        switch (b) {
            case 0:
                if (z && (zaVar = g51Var.a) != null) {
                    zaVar.E0(2);
                    break;
                }
                break;
            default:
                if (z && (zaVar2 = g51Var.a) != null) {
                    zaVar2.E0(3);
                    break;
                }
                break;
        }
    }

    @Override // qu3
    public final void b(Editable editable) {
        byte b = this.I;
        g51 g51Var = this.J;
        switch (b) {
            case 0:
                g51Var.n.c(g51Var.s.getText().toString(), g51Var.w.getText().toString());
                g51Var.m0(true);
                break;
            default:
                g51Var.n.c(g51Var.s.getText().toString(), g51Var.w.getText().toString());
                g51Var.m0(true);
                break;
        }
    }
}

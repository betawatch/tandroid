// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class si6 extends pg6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ mla f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si6(ui6 ui6Var, Context context, byte b) {
        super(ui6Var.y0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = ui6Var;
                super(ui6Var.y0, context);
                break;
            default:
                this.f = ui6Var;
                break;
        }
    }

    @Override // pg6
    public final boolean a() {
        byte b = this.e;
        mla mlaVar = this.f;
        switch (b) {
            case 0:
                return ((ui6) mlaVar).o0;
            case 1:
                return ((ui6) mlaVar).o0;
            default:
                return ((qh6) mlaVar).Q;
        }
    }

    @Override // pg6
    public final boolean b() {
        byte b = this.e;
        mla mlaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    ui6 ui6Var = (ui6) mlaVar;
                    if (ui6Var.e0 <= 0 || ui6Var.a0 == null) {
                        break;
                    }
                }
                break;
            case 1:
                ui6 ui6Var2 = (ui6) mlaVar;
                if (isClickable() && getVisibility() == 0 && !ui6Var2.j0) {
                    si6 si6Var = ui6Var2.w;
                    if ((si6Var == null || si6Var.getVisibility() == 8) && !ui6Var2.o0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    qh6 qh6Var = (qh6) mlaVar;
                    if (qh6Var.T <= 0 || qh6Var.R == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si6(qh6 qh6Var, Context context) {
        super(qh6Var.e0, context);
        this.e = (byte) 2;
        this.f = qh6Var;
    }
}

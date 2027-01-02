// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ef1 extends qu3 {
    public final /* synthetic */ byte I = 0;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef1(hc9 hc9Var, Context context, ave aveVar) {
        super(context, "", true, false, 1024, aveVar);
        this.J = hc9Var;
    }

    @Override // qu3
    public final void b(Editable editable) {
        ef1 ef1Var;
        byte b = this.I;
        boolean z = true;
        Object obj = this.J;
        switch (b) {
            case 0:
                ff1 ff1Var = (ff1) obj;
                vja vjaVar = ff1Var.c;
                if (vjaVar != null && (ef1Var = ff1Var.a) != null) {
                    vjaVar.a(!TextUtils.isEmpty(ef1Var.getText()), true);
                    break;
                }
                break;
            default:
                hc9 hc9Var = (hc9) obj;
                e61 e61Var = hc9Var.s;
                if (e61Var != null) {
                    if (!hc9Var.d.optional && TextUtils.isEmpty(hc9Var.n.getText())) {
                        z = false;
                    }
                    e61Var.setEnabled(z);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef1(ff1 ff1Var, Context context, String str, ave aveVar) {
        super(context, str, false, false, -1, aveVar);
        this.J = ff1Var;
    }
}

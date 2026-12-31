// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kf1 extends zv3 {
    public final /* synthetic */ byte I = 1;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kf1(ag9 ag9Var, Context context, wue wueVar) {
        super(context, "", true, false, 1024, wueVar);
        this.J = ag9Var;
    }

    @Override // zv3
    public final void b(Editable editable) {
        kf1 kf1Var;
        byte b = this.I;
        boolean z = true;
        Object obj = this.J;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj;
                soa soaVar = lf1Var.c;
                if (soaVar != null && (kf1Var = lf1Var.a) != null) {
                    soaVar.a(!TextUtils.isEmpty(kf1Var.getText()), true);
                    break;
                }
                break;
            default:
                ag9 ag9Var = (ag9) obj;
                k61 k61Var = ag9Var.s;
                if (k61Var != null) {
                    if (!ag9Var.d.optional && TextUtils.isEmpty(ag9Var.n.getText())) {
                        z = false;
                    }
                    k61Var.setEnabled(z);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kf1(lf1 lf1Var, Context context, String str, wue wueVar) {
        super(context, str, false, false, -1, wueVar);
        this.J = lf1Var;
    }
}

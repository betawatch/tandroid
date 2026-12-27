// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hh1 extends q04 {
    public final /* synthetic */ byte I = 0;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh1(ys9 ys9Var, Context context, krd krdVar) {
        super(context, "", true, false, 1024, krdVar);
        this.J = ys9Var;
    }

    @Override // q04
    public final void b(Editable editable) {
        hh1 hh1Var;
        byte b = this.I;
        boolean z = true;
        Object obj = this.J;
        switch (b) {
            case 0:
                ih1 ih1Var = (ih1) obj;
                q4b q4bVar = ih1Var.c;
                if (q4bVar != null && (hh1Var = ih1Var.a) != null) {
                    q4bVar.a(!TextUtils.isEmpty(hh1Var.getText()), true);
                    break;
                }
                break;
            default:
                ys9 ys9Var = (ys9) obj;
                z71 z71Var = ys9Var.s;
                if (z71Var != null) {
                    if (!ys9Var.d.optional && TextUtils.isEmpty(ys9Var.n.getText())) {
                        z = false;
                    }
                    z71Var.setEnabled(z);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh1(ih1 ih1Var, Context context, String str, krd krdVar) {
        super(context, str, false, false, -1, krdVar);
        this.J = ih1Var;
    }
}

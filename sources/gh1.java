// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gh1 extends p04 {
    public final /* synthetic */ byte I = 0;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh1(zr9 zr9Var, Context context, bqd bqdVar) {
        super(context, "", true, false, 1024, bqdVar);
        this.J = zr9Var;
    }

    @Override // p04
    public final void b(Editable editable) {
        gh1 gh1Var;
        byte b = this.I;
        boolean z = true;
        Object obj = this.J;
        switch (b) {
            case 0:
                hh1 hh1Var = (hh1) obj;
                r3b r3bVar = hh1Var.c;
                if (r3bVar != null && (gh1Var = hh1Var.a) != null) {
                    r3bVar.a(!TextUtils.isEmpty(gh1Var.getText()), true);
                    break;
                }
                break;
            default:
                zr9 zr9Var = (zr9) obj;
                y71 y71Var = zr9Var.s;
                if (y71Var != null) {
                    if (!zr9Var.d.optional && TextUtils.isEmpty(zr9Var.n.getText())) {
                        z = false;
                    }
                    y71Var.setEnabled(z);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh1(hh1 hh1Var, Context context, String str, bqd bqdVar) {
        super(context, str, false, false, -1, bqdVar);
        this.J = hh1Var;
    }
}

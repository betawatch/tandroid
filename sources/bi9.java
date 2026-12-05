// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bi9 extends dw3 {
    public final /* synthetic */ ci9 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi9(ci9 ci9Var, Context context, hvb hvbVar) {
        super(context, "", true, false, 1024, hvbVar);
        this.F = ci9Var;
    }

    @Override // dw3
    public final void b(Editable editable) {
        ci9 ci9Var = this.F;
        b61 b61Var = ci9Var.s;
        if (b61Var != null) {
            b61Var.setEnabled(ci9Var.d.optional || !TextUtils.isEmpty(ci9Var.n.getText()));
        }
    }
}

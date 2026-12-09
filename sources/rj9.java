// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rj9 extends lw3 {
    public final /* synthetic */ sj9 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj9(sj9 sj9Var, Context context, iwb iwbVar) {
        super(context, "", true, false, 1024, iwbVar);
        this.F = sj9Var;
    }

    @Override // lw3
    public final void b(Editable editable) {
        sj9 sj9Var = this.F;
        l61 l61Var = sj9Var.s;
        if (l61Var != null) {
            l61Var.setEnabled(sj9Var.d.optional || !TextUtils.isEmpty(sj9Var.n.getText()));
        }
    }
}

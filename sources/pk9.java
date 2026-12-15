// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pk9 extends ax3 {
    public final /* synthetic */ qk9 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk9(qk9 qk9Var, Context context, cyb cybVar) {
        super(context, "", true, false, 1024, cybVar);
        this.F = qk9Var;
    }

    @Override // ax3
    public final void b(Editable editable) {
        qk9 qk9Var = this.F;
        o61 o61Var = qk9Var.s;
        if (o61Var != null) {
            o61Var.setEnabled(qk9Var.d.optional || !TextUtils.isEmpty(qk9Var.n.getText()));
        }
    }
}

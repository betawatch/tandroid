// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mk9 extends zw3 {
    public final /* synthetic */ nk9 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk9(nk9 nk9Var, Context context, yxb yxbVar) {
        super(context, "", true, false, 1024, yxbVar);
        this.F = nk9Var;
    }

    @Override // zw3
    public final void b(Editable editable) {
        nk9 nk9Var = this.F;
        o61 o61Var = nk9Var.s;
        if (o61Var != null) {
            o61Var.setEnabled(nk9Var.d.optional || !TextUtils.isEmpty(nk9Var.n.getText()));
        }
    }
}

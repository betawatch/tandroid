// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class jk9 extends xw3 {
    public final /* synthetic */ kk9 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk9(kk9 kk9Var, Context context, rxb rxbVar) {
        super(context, "", true, false, 1024, rxbVar);
        this.F = kk9Var;
    }

    @Override // xw3
    public final void b(Editable editable) {
        kk9 kk9Var = this.F;
        o61 o61Var = kk9Var.s;
        if (o61Var != null) {
            o61Var.setEnabled(kk9Var.d.optional || !TextUtils.isEmpty(kk9Var.n.getText()));
        }
    }
}

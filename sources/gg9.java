// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class gg9 extends hv3 {
    public final /* synthetic */ hg9 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg9(hg9 hg9Var, Context context, atb atbVar) {
        super(context, "", true, false, 1024, atbVar);
        this.F = hg9Var;
    }

    @Override // hv3
    public final void b(Editable editable) {
        hg9 hg9Var = this.F;
        o51 o51Var = hg9Var.s;
        if (o51Var != null) {
            o51Var.setEnabled(hg9Var.d.optional || !TextUtils.isEmpty(hg9Var.n.getText()));
        }
    }
}

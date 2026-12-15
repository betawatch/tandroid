// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class nk9 extends ax3 {
    public final /* synthetic */ ok9 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk9(ok9 ok9Var, Context context, ayb aybVar) {
        super(context, "", true, false, 1024, aybVar);
        this.F = ok9Var;
    }

    @Override // ax3
    public final void b(Editable editable) {
        ok9 ok9Var = this.F;
        o61 o61Var = ok9Var.s;
        if (o61Var != null) {
            o61Var.setEnabled(ok9Var.d.optional || !TextUtils.isEmpty(ok9Var.n.getText()));
        }
    }
}

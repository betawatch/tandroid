// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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

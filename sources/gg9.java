// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gg9 extends iv3 {
    public final /* synthetic */ hg9 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg9(hg9 hg9Var, Context context, ysb ysbVar) {
        super(context, "", true, false, 1024, ysbVar);
        this.F = hg9Var;
    }

    @Override // iv3
    public final void b(Editable editable) {
        hg9 hg9Var = this.F;
        o51 o51Var = hg9Var.s;
        if (o51Var != null) {
            o51Var.setEnabled(hg9Var.d.optional || !TextUtils.isEmpty(hg9Var.n.getText()));
        }
    }
}

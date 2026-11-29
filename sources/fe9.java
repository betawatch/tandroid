// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fe9 extends iv3 {
    public final /* synthetic */ ge9 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe9(ge9 ge9Var, Context context, wqb wqbVar) {
        super(context, "", true, false, 1024, wqbVar);
        this.F = ge9Var;
    }

    @Override // iv3
    public final void b(Editable editable) {
        ge9 ge9Var = this.F;
        c61 c61Var = ge9Var.s;
        if (c61Var != null) {
            c61Var.setEnabled(ge9Var.d.optional || !TextUtils.isEmpty(ge9Var.n.getText()));
        }
    }
}

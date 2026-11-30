// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cf9 extends nu3 {
    public final /* synthetic */ df9 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf9(df9 df9Var, Context context, trb trbVar) {
        super(context, "", true, false, 1024, trbVar);
        this.F = df9Var;
    }

    @Override // nu3
    public final void b(Editable editable) {
        df9 df9Var = this.F;
        d51 d51Var = df9Var.s;
        if (d51Var != null) {
            d51Var.setEnabled(df9Var.d.optional || !TextUtils.isEmpty(df9Var.n.getText()));
        }
    }
}

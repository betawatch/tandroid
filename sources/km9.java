// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class km9 extends bx3 {
    public final /* synthetic */ lm9 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public km9(lm9 lm9Var, Context context, k0c k0cVar) {
        super(context, "", true, false, 1024, k0cVar);
        this.F = lm9Var;
    }

    @Override // bx3
    public final void b(Editable editable) {
        lm9 lm9Var = this.F;
        l61 l61Var = lm9Var.s;
        if (l61Var != null) {
            l61Var.setEnabled(lm9Var.d.optional || !TextUtils.isEmpty(lm9Var.n.getText()));
        }
    }
}

// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ij9 extends jw3 {
    public final /* synthetic */ jj9 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ij9(jj9 jj9Var, Context context, ewb ewbVar) {
        super(context, "", true, false, 1024, ewbVar);
        this.F = jj9Var;
    }

    @Override // jw3
    public final void b(Editable editable) {
        jj9 jj9Var = this.F;
        l61 l61Var = jj9Var.s;
        if (l61Var != null) {
            l61Var.setEnabled(jj9Var.d.optional || !TextUtils.isEmpty(jj9Var.n.getText()));
        }
    }
}

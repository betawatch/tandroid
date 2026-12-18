// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mr9 extends nz3 {
    public final /* synthetic */ nr9 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mr9(nr9 nr9Var, Context context, f6c f6cVar) {
        super(context, "", true, false, 1024, f6cVar);
        this.I = nr9Var;
    }

    @Override // nz3
    public final void b(Editable editable) {
        nr9 nr9Var = this.I;
        f71 f71Var = nr9Var.s;
        if (f71Var != null) {
            f71Var.setEnabled(nr9Var.d.optional || !TextUtils.isEmpty(nr9Var.n.getText()));
        }
    }
}

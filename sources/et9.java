// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class et9 extends v04 {
    public final /* synthetic */ ft9 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public et9(ft9 ft9Var, Context context, h8c h8cVar) {
        super(context, "", true, false, 1024, h8cVar);
        this.I = ft9Var;
    }

    @Override // v04
    public final void b(Editable editable) {
        ft9 ft9Var = this.I;
        f81 f81Var = ft9Var.s;
        if (f81Var != null) {
            f81Var.setEnabled(ft9Var.d.optional || !TextUtils.isEmpty(ft9Var.n.getText()));
        }
    }
}

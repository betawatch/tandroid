// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class es9 extends t04 {
    public final /* synthetic */ fs9 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es9(fs9 fs9Var, Context context, z6c z6cVar) {
        super(context, "", true, false, 1024, z6cVar);
        this.I = fs9Var;
    }

    @Override // t04
    public final void b(Editable editable) {
        fs9 fs9Var = this.I;
        d81 d81Var = fs9Var.s;
        if (d81Var != null) {
            d81Var.setEnabled(fs9Var.d.optional || !TextUtils.isEmpty(fs9Var.n.getText()));
        }
    }
}

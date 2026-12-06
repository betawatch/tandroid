// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mi9 extends hw3 {
    public final /* synthetic */ ni9 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi9(ni9 ni9Var, Context context, nvb nvbVar) {
        super(context, "", true, false, 1024, nvbVar);
        this.F = ni9Var;
    }

    @Override // hw3
    public final void b(Editable editable) {
        ni9 ni9Var = this.F;
        g61 g61Var = ni9Var.s;
        if (g61Var != null) {
            g61Var.setEnabled(ni9Var.d.optional || !TextUtils.isEmpty(ni9Var.n.getText()));
        }
    }
}

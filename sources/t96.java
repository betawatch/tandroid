// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class t96 extends m59 {
    public final /* synthetic */ w96 p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t96(w96 w96Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = w96Var;
    }

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}

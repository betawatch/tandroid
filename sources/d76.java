// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class d76 extends z09 {
    public final /* synthetic */ g76 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d76(g76 g76Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.t1 = g76Var;
    }

    @Override // my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        super.dismiss();
        this.t1.F = null;
    }
}

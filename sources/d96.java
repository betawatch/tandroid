// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class d96 extends u39 {
    public final /* synthetic */ g96 p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d96(g96 g96Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = g96Var;
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}

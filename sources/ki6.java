// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ki6 extends df9 {
    public final /* synthetic */ ni6 s1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki6(ni6 ni6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.s1 = ni6Var;
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        this.s1.I = null;
    }
}

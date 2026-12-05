// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class o96 extends d59 {
    public final /* synthetic */ r96 p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o96(r96 r96Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = r96Var;
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}

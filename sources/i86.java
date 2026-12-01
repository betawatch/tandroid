// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class i86 extends d39 {
    public final /* synthetic */ l86 p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i86(l86 l86Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = l86Var;
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}

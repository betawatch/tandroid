// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ei6 extends ze9 {
    public final /* synthetic */ hi6 s1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ei6(hi6 hi6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.s1 = hi6Var;
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        this.s1.I = null;
    }
}

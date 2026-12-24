// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class lc6 extends m99 {
    public final /* synthetic */ oc6 p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc6(oc6 oc6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = oc6Var;
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}

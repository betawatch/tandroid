// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class c96 extends t39 {
    public final /* synthetic */ f96 p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c96(f96 f96Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = f96Var;
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}

// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class j86 extends c39 {
    public final /* synthetic */ m86 p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j86(m86 m86Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = m86Var;
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}

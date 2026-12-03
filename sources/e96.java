// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class e96 extends u39 {
    public final /* synthetic */ h96 p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e96(h96 h96Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = h96Var;
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}

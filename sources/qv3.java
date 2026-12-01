// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class qv3 extends Dialog {
    public final /* synthetic */ cv0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv3(cv0 cv0Var, Context context) {
        super(context);
        this.a = cv0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        rv3 rv3Var = (rv3) this.a.b;
        rv3Var.a.m(false);
        rv3Var.a.f();
    }
}

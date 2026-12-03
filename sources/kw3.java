// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class kw3 extends Dialog {
    public final /* synthetic */ pv0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kw3(pv0 pv0Var, Context context) {
        super(context);
        this.a = pv0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        lw3 lw3Var = (lw3) this.a.b;
        lw3Var.a.m(false);
        lw3Var.a.f();
    }
}

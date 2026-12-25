// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class a14 extends Dialog {
    public final /* synthetic */ lx0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a14(lx0 lx0Var, Context context) {
        super(context);
        this.a = lx0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        b14 b14Var = (b14) this.a.b;
        b14Var.a.m(false);
        b14Var.a.f();
    }
}

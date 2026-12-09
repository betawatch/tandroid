// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class tw3 extends Dialog {
    public final /* synthetic */ zv0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tw3(zv0 zv0Var, Context context) {
        super(context);
        this.a = zv0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        uw3 uw3Var = (uw3) this.a.b;
        uw3Var.a.m(false);
        uw3Var.a.f();
    }
}

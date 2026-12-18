// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class uz3 extends Dialog {
    public final /* synthetic */ nw0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz3(nw0 nw0Var, Context context) {
        super(context);
        this.a = nw0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        vz3 vz3Var = (vz3) this.a.b;
        vz3Var.a.m(false);
        vz3Var.a.f();
    }
}

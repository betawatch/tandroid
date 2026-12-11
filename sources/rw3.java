// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class rw3 extends Dialog {
    public final /* synthetic */ zv0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rw3(zv0 zv0Var, Context context) {
        super(context);
        this.a = zv0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        sw3 sw3Var = (sw3) this.a.b;
        sw3Var.a.m(false);
        sw3Var.a.f();
    }
}

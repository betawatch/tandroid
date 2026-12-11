// default package

import android.app.Activity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ph5 extends da6 {
    public final /* synthetic */ qh5 O2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ph5(qh5 qh5Var, qh5 qh5Var2, Activity activity, int i, int i2, ewb ewbVar) {
        super(i, i2, ewbVar, activity, qh5Var2);
        this.O2 = qh5Var;
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        this.O2.C0 = false;
    }

    @Override // vy0
    public final void i0() {
        this.O2.C0 = false;
    }
}

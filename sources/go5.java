// default package

import android.app.Activity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class go5 extends kh6 {
    public final /* synthetic */ ho5 R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go5(ho5 ho5Var, ho5 ho5Var2, Activity activity, int i, int i2, krd krdVar) {
        super(i, i2, krdVar, activity, ho5Var2);
        this.R2 = ho5Var;
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        this.R2.F0 = false;
    }

    @Override // d01
    public final void j0() {
        this.R2.F0 = false;
    }
}

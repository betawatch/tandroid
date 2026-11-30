// default package

import android.app.Activity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ad5 extends o56 {
    public final /* synthetic */ bd5 S2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad5(bd5 bd5Var, bd5 bd5Var2, Activity activity, int i, int i2, kqb kqbVar) {
        super(i, i2, kqbVar, activity, bd5Var2);
        this.S2 = bd5Var;
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        this.S2.C0 = false;
    }

    @Override // nx0
    public final void x() {
        this.S2.C0 = false;
    }
}

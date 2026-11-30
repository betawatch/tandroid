// default package

import android.app.Activity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ee5 extends s66 {
    public final /* synthetic */ fe5 S2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee5(fe5 fe5Var, fe5 fe5Var2, Activity activity, int i, int i2, trb trbVar) {
        super(i, i2, trbVar, activity, fe5Var2);
        this.S2 = fe5Var;
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        this.S2.C0 = false;
    }

    @Override // nx0
    public final void w() {
        this.S2.C0 = false;
    }
}

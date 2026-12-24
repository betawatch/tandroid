// default package

import android.app.Activity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class aj5 extends qb6 {
    public final /* synthetic */ bj5 O2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj5(bj5 bj5Var, bj5 bj5Var2, Activity activity, int i, int i2, k0c k0cVar) {
        super(i, i2, k0cVar, activity, bj5Var2);
        this.O2 = bj5Var;
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        this.O2.C0 = false;
    }

    @Override // ry0
    public final void i0() {
        this.O2.C0 = false;
    }
}

// default package

import android.app.Activity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class cf5 extends o76 {
    public final /* synthetic */ df5 O2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf5(df5 df5Var, df5 df5Var2, Activity activity, int i, int i2, atb atbVar) {
        super(i, i2, atbVar, activity, df5Var2);
        this.O2 = df5Var;
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        super.dismiss();
        this.O2.C0 = false;
    }

    @Override // yx0
    public final void i0() {
        this.O2.C0 = false;
    }
}

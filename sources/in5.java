// default package

import android.app.Activity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class in5 extends ig6 {
    public final /* synthetic */ jn5 R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public in5(jn5 jn5Var, jn5 jn5Var2, Activity activity, int i, int i2, f6c f6cVar) {
        super(i, i2, f6cVar, activity, jn5Var2);
        this.R2 = jn5Var;
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        super.dismiss();
        this.R2.F0 = false;
    }

    @Override // jz0
    public final void h0() {
        this.R2.F0 = false;
    }
}

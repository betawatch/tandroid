// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dh6 extends ke9 {
    public final /* synthetic */ gh6 s1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dh6(gh6 gh6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.s1 = gh6Var;
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        super.dismiss();
        this.s1.I = null;
    }
}

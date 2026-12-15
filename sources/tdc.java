// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class tdc extends bec {
    public final /* synthetic */ wrb P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tdc(Context context, String str, String str2, CharSequence charSequence, wrb wrbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = wrbVar;
    }

    @Override // bec, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        wrb wrbVar = this.P1;
        if (wrbVar != null) {
            wrbVar.run();
        }
    }
}

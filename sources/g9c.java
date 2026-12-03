// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class g9c extends o9c {
    public final /* synthetic */ ncb P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g9c(Context context, String str, String str2, CharSequence charSequence, ncb ncbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = ncbVar;
    }

    @Override // o9c, ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        super.dismiss();
        ncb ncbVar = this.P1;
        if (ncbVar != null) {
            ncbVar.run();
        }
    }
}

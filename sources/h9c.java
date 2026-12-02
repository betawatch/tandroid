// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class h9c extends p9c {
    public final /* synthetic */ ocb P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9c(Context context, String str, String str2, CharSequence charSequence, ocb ocbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = ocbVar;
    }

    @Override // p9c, ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        super.dismiss();
        ocb ocbVar = this.P1;
        if (ocbVar != null) {
            ocbVar.run();
        }
    }
}

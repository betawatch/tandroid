// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gnc extends onc {
    public final /* synthetic */ tsb S1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gnc(Context context, String str, String str2, CharSequence charSequence, tsb tsbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.S1 = tsbVar;
    }

    @Override // onc, h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        tsb tsbVar = this.S1;
        if (tsbVar != null) {
            tsbVar.run();
        }
    }
}

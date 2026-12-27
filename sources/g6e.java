// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g6e extends o6e {
    public final /* synthetic */ ptb S1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6e(Context context, String str, String str2, CharSequence charSequence, ptb ptbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.S1 = ptbVar;
    }

    @Override // o6e, d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        ptb ptbVar = this.S1;
        if (ptbVar != null) {
            ptbVar.run();
        }
    }
}

// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class noc extends voc {
    public final /* synthetic */ vub S1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public noc(Context context, String str, String str2, CharSequence charSequence, vub vubVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.S1 = vubVar;
    }

    @Override // voc, i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        vub vubVar = this.S1;
        if (vubVar != null) {
            vubVar.run();
        }
    }
}

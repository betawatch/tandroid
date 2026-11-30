// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class a6c extends i6c {
    public final /* synthetic */ ibb T1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6c(Context context, String str, String str2, CharSequence charSequence, ibb ibbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.T1 = ibbVar;
    }

    @Override // i6c, nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        ibb ibbVar = this.T1;
        if (ibbVar != null) {
            ibbVar.run();
        }
    }
}

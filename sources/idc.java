// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class idc extends qdc {
    public final /* synthetic */ vtb P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public idc(Context context, String str, String str2, CharSequence charSequence, vtb vtbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = vtbVar;
    }

    @Override // qdc, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        vtb vtbVar = this.P1;
        if (vtbVar != null) {
            vtbVar.run();
        }
    }
}

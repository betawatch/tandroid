// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pbc extends xbc {
    public final /* synthetic */ hub P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pbc(Context context, String str, String str2, CharSequence charSequence, hub hubVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = hubVar;
    }

    @Override // xbc, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        hub hubVar = this.P1;
        if (hubVar != null) {
            hubVar.run();
        }
    }
}

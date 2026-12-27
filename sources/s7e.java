// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class s7e extends a8e {
    public final /* synthetic */ oub S1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7e(Context context, String str, String str2, CharSequence charSequence, oub oubVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.S1 = oubVar;
    }

    @Override // a8e, d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        oub oubVar = this.S1;
        if (oubVar != null) {
            oubVar.run();
        }
    }
}

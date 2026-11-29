// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k6c extends s6c {
    public final /* synthetic */ bab T1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6c(Context context, String str, String str2, CharSequence charSequence, bab babVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.T1 = babVar;
    }

    @Override // s6c, my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        super.dismiss();
        bab babVar = this.T1;
        if (babVar != null) {
            babVar.run();
        }
    }
}

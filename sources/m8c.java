// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class m8c extends u8c {
    public final /* synthetic */ ubb P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8c(Context context, String str, String str2, CharSequence charSequence, ubb ubbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = ubbVar;
    }

    @Override // u8c, yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        super.dismiss();
        ubb ubbVar = this.P1;
        if (ubbVar != null) {
            ubbVar.run();
        }
    }
}

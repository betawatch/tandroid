// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class o8c extends w8c {
    public final /* synthetic */ pbb P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8c(Context context, String str, String str2, CharSequence charSequence, pbb pbbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = pbbVar;
    }

    @Override // w8c, yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        super.dismiss();
        pbb pbbVar = this.P1;
        if (pbbVar != null) {
            pbbVar.run();
        }
    }
}

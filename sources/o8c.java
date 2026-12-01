// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
